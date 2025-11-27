package id.zappy.server.lite.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import id.zappy.common.service.integration.zappyai.BaseHttpClient;
import id.zappy.server.lite.config.properties.CameraProperties;
import id.zappy.server.lite.config.properties.IntegrationProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.entity.Camera;
import id.zappy.server.lite.exception.ApplicationErrorCode;
import id.zappy.server.lite.exception.HttpClientException;
import id.zappy.server.lite.exception.ServiceException;
import id.zappy.server.lite.mapper.CameraMapper;
import id.zappy.server.lite.messaging.LicensePlateRecognitionPipeline;
import id.zappy.server.lite.model.enums.CameraStatus;
import id.zappy.server.lite.model.enums.InferenceStatus;
import id.zappy.server.lite.model.request.CameraRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.CameraResponse;
import id.zappy.server.lite.repository.CameraRepository;
import id.zappy.server.lite.service.CameraService;
import id.zappy.server.lite.service.integration.go2rtc.Go2RtcHttpClient;
import id.zappy.server.lite.service.integration.zappyai.InitInferenceRequest;
import id.zappy.server.lite.service.integration.zappyai.ZappyAiHttpClient;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * The type Camera service.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class CameraServiceImpl implements CameraService {

    private final CameraRepository cameraRepository;
    private final CameraMapper cameraMapper;
    private final Go2RtcHttpClient go2RtcHttpClient;
    private final IntegrationProperties integrationProps;
    private final ZappyProperties zappyProperties;
    private final ZappyAiHttpClient zappyAiHttpClient;
    private final LicensePlateRecognitionPipeline lprPipeline;

    /**
     * The constant CAMERA_TOPIC_PREFIX.
     */
    public static final String CAMERA_TOPIC_PREFIX = "zappy.license_plate_recognition.%s";
    /**
     * The constant CAMERA_TOPIC_PATTERN.
     */
    public static final String CAMERA_TOPIC_PATTERN = "zappy\\.license_plate_recognition\\.(.+)";

    @Override
    public BaseListResponse<CameraResponse> findAll() {
        List<Camera> cameras = cameraRepository.findAll();
        List<CameraResponse> responses = cameras.stream()
            .map(this::toDto)
            .toList();
        return BaseListResponse.<CameraResponse>builder()
            .list(responses)
            .build();
    }

    private CameraResponse toDto(Camera camera) {
        CameraResponse response = cameraMapper.toDto(camera);
        response.setCameraStatus(CameraStatus.OFFLINE);
        response.setStatus(InferenceStatus.STOPPED);

        String cameraId = String.valueOf(camera.getId());
        CompletableFuture<Void> inferenceStatus = zappyAiHttpClient.getInferenceState(cameraId)
            .thenAccept(state -> response.setStatus(state.getStatus()))
            .exceptionally(e -> {
                log.error("Error when retrieve inference status", e);
                return null;
            });
        CompletableFuture<Void> streamInfo = go2RtcHttpClient.streamInfo(camera.getTopic())
            .thenAccept(stream -> {
                JsonNode producers = stream.path("producers");
                if (!producers.isEmpty() && producers.get(0).has("sdp")) {
                    response.setCameraStatus(CameraStatus.ONLINE);
                }
            })
            .exceptionally(e -> {
                log.error("Error when retrieve camera status", e);
                return null;
            });
        CompletableFuture.allOf(inferenceStatus, streamInfo).join();
        return response;

    }

    @Override
    public BaseValueResponse<CameraResponse> findById(Integer id) {
        Camera camera = this.findByIdOrThrow(id);
        return BaseValueResponse.<CameraResponse>builder()
            .value(toDto(camera))
            .build();
    }

    @Override
    @Transactional
    public BaseValueResponse<CameraResponse> update(Integer id, CameraRequest request) {
        Camera camera = this.findByIdOrThrow(id);
        camera = cameraMapper.update(request, camera);
        if (!camera.getSource().equals(request.getSource())) {
            camera.setOutput(this.createOutputUrl(camera.getTopic(), request.getSource()));
        }
        camera = cameraRepository.save(camera);
        return BaseValueResponse.<CameraResponse>builder()
            .value(toDto(camera))
            .build();
    }

    @Override
    @Transactional
    public BaseValueResponse<CameraResponse> save(CameraRequest request) {
        CameraProperties cameraProperties = zappyProperties.getCamera();
        long cameraCount = cameraRepository.count();
        if (cameraCount >= cameraProperties.getMaxCount()) {
            throw new ServiceException(ApplicationErrorCode.CAMERA_LIMIT_EXCEEDED);
        }

        Camera camera = new Camera();
        camera.setMaxFps(cameraProperties.getMaxFps());
        camera.setObjectDetectionThreshold(cameraProperties.getObjectDetectionThreshold());
        camera.setLicensePlateThreshold(cameraProperties.getLicensePlateThreshold());
        camera.setOcrThreshold(cameraProperties.getOcrThreshold());
        camera = cameraMapper.update(request, camera);
        camera = cameraRepository.save(camera);
        camera.setTopic(String.format(CAMERA_TOPIC_PREFIX, camera.getId()));
        camera.setOutput(this.createOutputUrl(camera.getTopic(), request.getSource()));
        camera = cameraRepository.save(camera);
        return BaseValueResponse.<CameraResponse>builder()
            .value(toDto(camera))
            .build();
    }

    private String createOutputUrl(String streamName, String source) {
        go2RtcHttpClient.createStream(streamName, source).exceptionally(e -> {
            if (e instanceof ExecutionException executionException) {
                BaseHttpClient.throwEncapsulatedException(executionException);
            }
            return null;
        });
        String ws = integrationProps.getGo2rtc().getWebsocketEndpoint();
        return String.format("%s/api/ws?src=%s", ws, streamName);
    }

    @Override
    public BaseResponse deleteById(Integer id) {
        Camera camera = this.findByIdOrThrow(id);
        go2RtcHttpClient.deleteStream(camera.getTopic());
        cameraRepository.delete(camera);
        return BaseResponse.builder()
            .build();
    }

    @Override
    public BaseResponse startAIProcess(Integer id) {
        Camera camera = this.findByIdOrThrow(id);

        try {
            InitInferenceRequest request = cameraMapper.toInitInferenceRequest(camera);
            zappyAiHttpClient.startInference(request).get();
            lprPipeline.start(camera.getTopic());
            return BaseResponse.builder().build();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            String exists = "Stream already exists";
            Throwable cause = e.getCause();
            if (cause instanceof HttpClientException ex && ex.getMessage().equals(exists)) {
                lprPipeline.start(camera.getTopic());
                return BaseResponse.builder().build();
            }
            BaseHttpClient.throwEncapsulatedException(e);
        }

        return BaseResponse.builder()
            .success(false)
            .build();
    }

    @Override
    public BaseResponse stopAIProcess(Integer id) {
        Camera camera = this.findByIdOrThrow(id);
        lprPipeline.stop(camera.getTopic());
        return BaseResponse.builder().build();
    }

    private Camera findByIdOrThrow(Integer id) {
        return cameraRepository.findById(id)
            .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
    }
}
