package id.zappy.server.service.integration.zappyai;

import id.zappy.common.exception.HttpClientException;
import id.zappy.common.service.integration.zappyai.BaseHttpClient;
import id.zappy.server.entity.Camera;
import id.zappy.server.exception.ApplicationErrorCode;
import id.zappy.server.exception.ServiceException;
import id.zappy.server.model.request.integration.zappyai.InitInferenceRequest;
import id.zappy.server.model.request.integration.zappyai.StreamInferenceRequest;
import id.zappy.server.model.response.BaseResponse;
import id.zappy.server.model.response.integration.zappyai.AiBaseResponse;
import id.zappy.server.repository.CameraRepository;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * The implementation for AI service.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class AiServiceImpl implements AiService {

    private final CameraRepository cameraRepository;
    private final ZappyAiHttpClient zappyAiHttpClient;

    @Override
    public BaseResponse start(InitInferenceRequest request) {
        Camera camera = this.findCameraByNameSourceOrThrow(request.getName(), request.getSource());
        List<String> aiEngineList = extractAiEngine(camera.getAiEngines());
        AiBaseResponse response = null;

        try {
            for (String topic : aiEngineList) {
                response = (AiBaseResponse) zappyAiHttpClient.startInference(request, topic).get();
            }
            return response != null
                ? AiBaseResponse.builder()  // Using static access
                .message(response.getMessage())
                .build()
                : BaseResponse.builder().success(false).build();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            return handleExecutionException(e);
        }

        return BaseResponse.builder().success(false).build();
    }

    @Override
    public BaseResponse stop(String name) {
        Camera camera = this.findByNameOrThrow(name);
        List<String> aiEngineList = extractAiEngine(camera.getAiEngines());

        try {
            for (String topic : aiEngineList) {
                zappyAiHttpClient.stopInference(camera.getName(), topic).get();
            }
            return BaseResponse.builder().success(true).build();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            return handleExecutionException(e);
        }

        return BaseResponse.builder().success(false).build();
    }

    @Override
    public BaseResponse stream(StreamInferenceRequest request) {
        Camera camera = this.findByNameOrThrow(request.getName());
        List<String> aiEngineList = extractAiEngine(camera.getAiEngines());

        try {
            for (String topic : aiEngineList) {
                zappyAiHttpClient.streamAttribute(request, topic).get();
            }
            return BaseResponse.builder().success(true).build();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            return handleExecutionException(e);
        }

        return BaseResponse.builder().success(false).build();
    }

    private List<String> extractAiEngine(String engine) {
        return Arrays.stream(engine.split(",")).toList();
    }

    private Camera findByNameOrThrow(String name) {
        return cameraRepository.findByName(name)
            .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
    }

    private Camera findCameraByNameSourceOrThrow(String name, String source) {
        return cameraRepository.findByNameSource(name, source)
            .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
    }

    private BaseResponse handleExecutionException(ExecutionException e) {
        String exists = "stream already exists";
        Throwable cause = e.getCause();
        if (cause instanceof HttpClientException ex && ex.getMessage().equals(exists)) {
            return AiBaseResponse.builder()
                .message(exists)
                .build();
        }
        BaseHttpClient.throwEncapsulatedException(e);
        return BaseResponse.builder().success(false).build();
    }
}
