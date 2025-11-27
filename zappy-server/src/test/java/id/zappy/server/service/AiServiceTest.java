package id.zappy.server.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import id.zappy.common.exception.HttpClientException;
import id.zappy.server.entity.Camera;
import id.zappy.server.mapper.CameraMapper;
import id.zappy.server.model.request.integration.zappyai.InitInferenceRequest;
import id.zappy.server.model.request.integration.zappyai.StreamInferenceRequest;
import id.zappy.server.model.response.BaseResponse;
import id.zappy.server.model.response.integration.zappyai.AiBaseResponse;
import id.zappy.server.repository.CameraRepository;
import id.zappy.server.service.integration.zappyai.AiServiceImpl;
import id.zappy.server.service.integration.zappyai.ZappyAiHttpClient;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class AiServiceTest {

    @Mock
    private CameraRepository cameraRepository;

    @Mock
    private CameraMapper cameraMapper;

    @Mock
    private ZappyAiHttpClient zappyAiHttpClient;

    @InjectMocks
    private AiServiceImpl aiServiceImpl;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private Camera createSampleCamera() {
        Camera camera = new Camera();
        camera.setName("camera1");
        camera.setRtspUrl("");
        camera.setAiEngines("fr,lpr,oc");
        return camera;
    }

    private void mockCameraRepositoryFindByName(String name, Camera camera) {
        when(cameraRepository.findByName(name)).thenReturn(Optional.of(camera));
    }

    private void mockCameraRepositoryFindByNameSource(String name, String source, Camera camera) {
        when(cameraRepository.findByNameSource(name, source)).thenReturn(Optional.of(camera));
    }

    private void mockZappyAiHttpClientStartInference(InitInferenceRequest request) {
        when(zappyAiHttpClient.startInference(any(InitInferenceRequest.class), anyString()))
            .thenReturn(CompletableFuture.failedFuture(new HttpClientException("Test error")));
    }

    private void mockZappyAiHttpClientStopInference(String cameraId) {
        when(zappyAiHttpClient.stopInference(anyString(), anyString()))
            .thenReturn(CompletableFuture.failedFuture(new HttpClientException("Test error")));
    }

    private void mockZappyAiHttpClientStreamInference(StreamInferenceRequest request) {
        when(zappyAiHttpClient.streamAttribute(any(StreamInferenceRequest.class), anyString()))
            .thenReturn(CompletableFuture.failedFuture(new HttpClientException("Test error")));
    }

    private void assertBaseResponse(BaseResponse response) {
        assertNotNull(response);
    }

    @Test
    void testStartInferenceSuccessful() throws Exception {
        InitInferenceRequest request = new InitInferenceRequest();
        request.setName("camera1");
        request.setSource("");

        Camera mockCamera = createSampleCamera();
        mockCameraRepositoryFindByNameSource("camera1", "", mockCamera);
        when(zappyAiHttpClient.startInference(any(), any())).thenReturn(
            CompletableFuture.completedFuture(new AiBaseResponse()));

        BaseResponse response = aiServiceImpl.start(request);
        assertBaseResponse(response);
    }

    @Test
    void testStopInferenceSuccessful() throws Exception {
        String cameraId = "testCameraId";

        Camera mockCamera = createSampleCamera();
        mockCamera.setName("camera1");
        mockCameraRepositoryFindByName(cameraId, mockCamera);
        when(zappyAiHttpClient.stopInference(any(), any())).thenReturn(
            CompletableFuture.completedFuture(new AiBaseResponse()));

        BaseResponse response = aiServiceImpl.stop(cameraId);
        assertBaseResponse(response);
    }

    @Test
    void testStreamInferenceSuccessful() throws Exception {
        StreamInferenceRequest request = new StreamInferenceRequest();
        request.setName("camera1");
        request.setAttribute("");

        Camera mockCamera = createSampleCamera();
        mockCameraRepositoryFindByName("camera1", mockCamera);
        when(zappyAiHttpClient.streamAttribute(any(), any())).thenReturn(
            CompletableFuture.completedFuture(new AiBaseResponse()));

        BaseResponse response = aiServiceImpl.stream(request);
        assertBaseResponse(response);
    }

    @Test
    void testStartInferenceExecutionException() {
        InitInferenceRequest request = new InitInferenceRequest();
        request.setName("camera1");
        request.setSource("source1");

        Camera camera = createSampleCamera();
        mockCameraRepositoryFindByNameSource("camera1", "source1", camera);
        mockZappyAiHttpClientStartInference(request);

        HttpClientException exception = assertThrows(HttpClientException.class, () -> {
            aiServiceImpl.start(request);
        });

        assertEquals("Test error", exception.getMessage());
        verify(zappyAiHttpClient, times(1)).startInference(any(InitInferenceRequest.class),
            anyString());
    }

    @Test
    void testStopInferenceExecutionException() {
        Camera camera = createSampleCamera();
        mockCameraRepositoryFindByName("camera1", camera);
        mockZappyAiHttpClientStopInference("camera1");

        HttpClientException exception = assertThrows(HttpClientException.class, () -> {
            aiServiceImpl.stop("camera1");
        });

        assertEquals("Test error", exception.getMessage());
        verify(zappyAiHttpClient, times(1)).stopInference(anyString(), anyString());
    }

    @Test
    void testStreamInferenceExecutionException() {
        StreamInferenceRequest request = new StreamInferenceRequest();
        request.setName("camera1");

        Camera camera = createSampleCamera();
        mockCameraRepositoryFindByName("camera1", camera);
        mockZappyAiHttpClientStreamInference(request);

        HttpClientException exception = assertThrows(HttpClientException.class, () -> {
            aiServiceImpl.stream(request);
        });

        assertEquals("Test error", exception.getMessage());
        verify(zappyAiHttpClient, times(1)).streamAttribute(any(StreamInferenceRequest.class),
            anyString());
    }

    @Test
    void testStartInferenceHttpClientExceptionStreamExists() {
        InitInferenceRequest request = new InitInferenceRequest();
        request.setName("camera1");
        request.setSource("source1");

        Camera camera = createSampleCamera();
        mockCameraRepositoryFindByNameSource("camera1", "source1", camera);

        // Mocking the zappyAiHttpClient to throw an HttpClientException with the specific message
        when(zappyAiHttpClient.startInference(any(InitInferenceRequest.class), anyString()))
            .thenReturn(
                CompletableFuture.failedFuture(new HttpClientException("stream already exists")));

        BaseResponse response = aiServiceImpl.start(request);

        // Assert that the response is not null and contains the expected message
        assertNotNull(response);
        assertEquals("stream already exists", ((AiBaseResponse) response).getMessage());
        verify(zappyAiHttpClient, times(1)).startInference(any(InitInferenceRequest.class),
            anyString());
    }
}
