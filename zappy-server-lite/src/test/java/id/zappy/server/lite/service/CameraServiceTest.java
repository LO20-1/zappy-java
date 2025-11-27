package id.zappy.server.lite.service;

import com.fasterxml.jackson.databind.JsonNode;
import id.zappy.server.lite.config.properties.CameraProperties;
import id.zappy.server.lite.config.properties.Go2RtcProperties;
import id.zappy.server.lite.config.properties.IntegrationProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.entity.Camera;
import id.zappy.server.lite.mapper.CameraMapper;
import id.zappy.server.lite.messaging.LicensePlateRecognitionPipeline;
import id.zappy.server.lite.model.request.CameraRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.CameraResponse;
import id.zappy.server.lite.repository.CameraRepository;
import id.zappy.server.lite.service.impl.CameraServiceImpl;
import id.zappy.server.lite.service.integration.go2rtc.Go2RtcHttpClient;
import id.zappy.server.lite.service.integration.zappyai.InferenceStateResponse;
import id.zappy.server.lite.service.integration.zappyai.InitInferenceRequest;
import id.zappy.server.lite.service.integration.zappyai.ZappyAiHttpClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CameraServiceTest {

    @Mock
    private CameraRepository cameraRepository;

    @Mock
    private CameraMapper cameraMapper;

    @Mock
    private Go2RtcHttpClient go2RtcHttpClient;

    @Mock
    private ZappyAiHttpClient zappyAiHttpClient;

    @Mock
    private LicensePlateRecognitionPipeline lprPipeline;

    @Mock
    private ZappyProperties zappyProperties;

    @Mock
    private IntegrationProperties integrationProperties;

    @InjectMocks
    private CameraServiceImpl cameraService;

    @Test
    void testFindAll() {
        Camera camera1 = new Camera();
        camera1.setId(1);
        camera1.setTopic("camera-1");

        Camera camera2 = new Camera();
        camera2.setId(2);
        camera2.setTopic("camera-2");

        List<Camera> cameras = Arrays.asList(camera1, camera2);
        when(cameraRepository.findAll()).thenReturn(cameras);

        CameraResponse response1 = CameraResponse.builder()
                .id(camera1.getId())
                .topic(camera1.getTopic())
                .build();
        CameraResponse response2 = CameraResponse.builder()
                .id(camera2.getId())
                .topic(camera2.getTopic())
                .build();

        when(cameraMapper.toDto(camera1)).thenReturn(response1);
        when(cameraMapper.toDto(camera2)).thenReturn(response2);

        InferenceStateResponse inference1 = new InferenceStateResponse();
        InferenceStateResponse inference2 = new InferenceStateResponse();
        when(zappyAiHttpClient.getInferenceState("1"))
                .thenReturn(CompletableFuture.completedFuture(inference1));
        when(zappyAiHttpClient.getInferenceState("2"))
                .thenReturn(CompletableFuture.completedFuture(inference2));

        when(go2RtcHttpClient.streamInfo("camera-1"))
                .thenReturn(CompletableFuture.completedFuture(mock(JsonNode.class)));
        when(go2RtcHttpClient.streamInfo("camera-2"))
                .thenReturn(CompletableFuture.completedFuture(mock(JsonNode.class)));

        BaseListResponse<CameraResponse> result = cameraService.findAll();

        assertNotNull(result);
        assertEquals(2, result.getList().size());
        verify(cameraRepository).findAll();
    }

    @Test
    void testFindById() {
        Camera camera = new Camera();
        camera.setId(1);
        camera.setTopic("camera-1");
        when(cameraRepository.findById(1)).thenReturn(Optional.of(camera));

        CameraResponse response = CameraResponse.builder()
                .id(camera.getId())
                .build();

        InferenceStateResponse inference = new InferenceStateResponse();
        when(zappyAiHttpClient.getInferenceState("1"))
                .thenReturn(CompletableFuture.completedFuture(inference));
        when(go2RtcHttpClient.streamInfo("camera-1"))
                .thenReturn(CompletableFuture.completedFuture(mock(JsonNode.class)));
        when(cameraMapper.toDto(camera)).thenReturn(response);

        BaseValueResponse<CameraResponse> result = cameraService.findById(1);

        assertNotNull(result);
        assertEquals(response, result.getValue());
        verify(cameraRepository).findById(1);
    }

    @Test
    void testSave() {
        CameraRequest request = new CameraRequest();
        request.setSource("rtsp://example:8080");
        Camera camera = new Camera();
        camera.setId(1);
        camera.setTopic("zappy.license_plate_recognition.1");
        CameraProperties cameraProperties = new CameraProperties();

        cameraProperties.setMaxCount(10);
        when(zappyProperties.getCamera()).thenReturn(cameraProperties);
        when(cameraRepository.count()).thenReturn(5L);

        when(cameraMapper.update(any(), any())).thenReturn(camera);
        when(cameraRepository.save(any(Camera.class))).thenReturn(camera);

        when(go2RtcHttpClient.createStream(camera.getTopic(), request.getSource()))
                .thenReturn(CompletableFuture.completedFuture(mock(BaseResponse.class)));
        when(integrationProperties.getGo2rtc()).thenReturn(mock(Go2RtcProperties.class));
        when(integrationProperties.getGo2rtc().getWebsocketEndpoint()).thenReturn("http://go-rtc.com");

        CameraResponse response = CameraResponse.builder()
                .id(camera.getId())
                .build();
        InferenceStateResponse inference = new InferenceStateResponse();
        when(zappyAiHttpClient.getInferenceState("1"))
                .thenReturn(CompletableFuture.completedFuture(inference));
        when(go2RtcHttpClient.streamInfo(camera.getTopic()))
                .thenReturn(CompletableFuture.completedFuture(mock(JsonNode.class)));
        when(cameraMapper.toDto(camera)).thenReturn(response);

        BaseValueResponse<CameraResponse> result = cameraService.save(request);

        assertNotNull(result);
        verify(cameraRepository).count();
        verify(cameraRepository, times(2)).save(any(Camera.class));
    }

    @Test
    void testUpdate() {
        CameraRequest request = new CameraRequest();
        request.setSource("new-source");

        Camera camera = new Camera();
        camera.setId(1);
        camera.setSource("old-source");
        when(cameraRepository.findById(1)).thenReturn(Optional.of(camera));
        when(cameraMapper.update(request, camera)).thenReturn(camera);
        when(cameraRepository.save(any(Camera.class))).thenReturn(camera);

        when(go2RtcHttpClient.createStream(camera.getTopic(), request.getSource()))
                .thenReturn(CompletableFuture.completedFuture(mock(BaseResponse.class)));
        when(integrationProperties.getGo2rtc()).thenReturn(mock(Go2RtcProperties.class));
        when(integrationProperties.getGo2rtc().getWebsocketEndpoint()).thenReturn("http://go-rtc.com");

        CameraResponse response = CameraResponse.builder()
                .id(camera.getId())
                .build();
        InferenceStateResponse inference = new InferenceStateResponse();
        when(zappyAiHttpClient.getInferenceState("1"))
                .thenReturn(CompletableFuture.completedFuture(inference));
        when(go2RtcHttpClient.streamInfo(camera.getTopic()))
                .thenReturn(CompletableFuture.completedFuture(mock(JsonNode.class)));
        when(cameraMapper.toDto(camera)).thenReturn(response);

        BaseValueResponse<CameraResponse> result = cameraService.update(1, request);

        assertNotNull(result);
        verify(cameraRepository).findById(1);
        verify(cameraRepository).save(camera);
    }

    @Test
    void testDeleteById() {
        Camera camera = new Camera();
        when(cameraRepository.findById(1)).thenReturn(Optional.of(camera));

        BaseResponse result = cameraService.deleteById(1);

        assertNotNull(result);
        verify(cameraRepository).delete(camera);
        verify(go2RtcHttpClient).deleteStream(camera.getTopic());
    }

    @Test
    void testStartAIProcess() {
        Camera camera = new Camera();
        camera.setTopic("camera-topic");
        when(cameraRepository.findById(1)).thenReturn(Optional.of(camera));

        CameraResponse response = CameraResponse.builder()
                .build();
        when(cameraMapper.toInitInferenceRequest(any())).thenReturn(mock(InitInferenceRequest.class));
        when(zappyAiHttpClient.startInference(any())).thenReturn(CompletableFuture.completedFuture(null));

        BaseResponse result = cameraService.startAIProcess(1);

        assertNotNull(result);
        verify(lprPipeline).start(camera.getTopic());
    }

    @Test
    void testStopAIProcess() {
        Camera camera = new Camera();
        camera.setTopic("camera-topic");
        when(cameraRepository.findById(1)).thenReturn(Optional.of(camera));

        BaseResponse result = cameraService.stopAIProcess(1);

        assertNotNull(result);
        verify(lprPipeline).stop(camera.getTopic());
    }

}