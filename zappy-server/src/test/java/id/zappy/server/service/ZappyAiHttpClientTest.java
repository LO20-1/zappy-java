package id.zappy.server.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.common.exception.HttpClientResponseException;
import id.zappy.server.config.properties.ZappyAiProperties;
import id.zappy.server.model.request.integration.zappyai.InitInferenceRequest;
import id.zappy.server.model.request.integration.zappyai.StreamInferenceRequest;
import id.zappy.server.model.response.BaseResponse;
import id.zappy.server.model.response.integration.zappyai.AiBaseResponse;
import id.zappy.server.service.integration.zappyai.ZappyAiHttpClient;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ZappyAiHttpClientTest {

    private ZappyAiHttpClient zappyAiHttpClient;
    private OkHttpClient mockHttpClient;
    private Call mockCall;
    private ObjectMapper objectMapper;
    private ZappyAiProperties properties;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        mockHttpClient = Mockito.mock(OkHttpClient.class);
        mockCall = Mockito.mock(Call.class);
        properties = new ZappyAiProperties();
        properties.setEndpoint("http://210.247.245.156:2020/");
        setCredentials("dummy", "dummy");
        zappyAiHttpClient = new ZappyAiHttpClient(properties, mockHttpClient, objectMapper);
    }

    private void setCredentials(String username, String password) {
        properties.setUsername(username);
        properties.setPassword(password);
    }

    private Response createResponse(int code, String message, String bodyContent) {
        return new Response.Builder()
            .code(code)
            .message(message)
            .protocol(okhttp3.Protocol.HTTP_1_1)
            .request(new Request.Builder().url("http://mock.api").build())
            .body(ResponseBody.create(bodyContent, okhttp3.MediaType.parse("application/json")))
            .build();
    }

    private void mockHttpCall(Response response) throws Exception {
        when(mockHttpClient.newCall(any())).thenReturn(mockCall);
        doAnswer(invocation -> {
            Callback callback = invocation.getArgument(0);
            callback.onResponse(mockCall, response);
            return null;
        }).when(mockCall).enqueue(any(Callback.class));
    }

    private void testFutureCompletion(CompletableFuture<BaseResponse> future,
                                      String expectedMessage) throws Exception {
        BaseResponse response = future.get(10, TimeUnit.SECONDS);
        assertNotNull(response);
        assertTrue(response instanceof AiBaseResponse);
        assertEquals(expectedMessage, ((AiBaseResponse) response).getMessage());
    }

    @Test
    void testInit_Success() {
        zappyAiHttpClient.init();

        assertNotNull(zappyAiHttpClient);
    }

    @Test
    void testStartInference_SuccessfulResponse() throws Exception {
        InitInferenceRequest request = new InitInferenceRequest();
        request.setName("cam1");
        request.setSource("rtsp://127.0.0.1:8554/faces1");

        Response tokenResponse = createResponse(200, "OK", "{\"access_token\": \"dummy-token\"}");
        when(mockCall.execute()).thenReturn(tokenResponse);

        Response inferenceResponse =
            createResponse(200, "OK", "{\"message\": \"Inference initialized\"}");
        mockHttpCall(inferenceResponse);

        CompletableFuture<BaseResponse> future =
            zappyAiHttpClient.startInference(request, "face-recognition");
        testFutureCompletion(future, "Inference initialized");
    }

    @Test
    void testStartInference_StreamAlreadyExists() throws Exception {
        InitInferenceRequest request = new InitInferenceRequest();
        request.setName("cam1");
        request.setSource("rtsp://127.0.0.1:8554/faces1");

        Response tokenResponse = createResponse(200, "OK", "{\"access_token\": \"dummy-token\"}");
        when(mockCall.execute()).thenReturn(tokenResponse);

        Response inferenceResponse =
            createResponse(409, "Stream already exists", "{\"detail\": \"Stream already exists\"}");
        mockHttpCall(inferenceResponse);

        CompletableFuture<BaseResponse> future =
            zappyAiHttpClient.startInference(request, "face-recognition");

        assertNotNull(future);
        assertTrue(future.isCompletedExceptionally());

        try {
            future.get(10, TimeUnit.SECONDS);
            fail("Expected an exception to be thrown but none was.");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            assertNotNull(cause);
            assertTrue(cause instanceof HttpClientResponseException);
            assertEquals("Stream already exists",
                ((HttpClientResponseException) cause).getMessage());
        }
    }

    @Test
    void testStopInference_SuccessfulResponse() throws Exception {
        String streamName = "testStream";
        String topic = "face-recognition";

        Response tokenResponse = createResponse(200, "OK", "{\"access_token\": \"dummy-token\"}");
        when(mockCall.execute()).thenReturn(tokenResponse);

        Response stopInferenceResponse =
            createResponse(200, "OK", "{\"message\": \"Inference stopped\"}");
        mockHttpCall(stopInferenceResponse);

        CompletableFuture<BaseResponse> future = zappyAiHttpClient.stopInference(streamName, topic);
        testFutureCompletion(future, "Inference stopped");
    }

    @Test
    void testStreamAttribute_SuccessfulResponse() throws Exception {
        StreamInferenceRequest request = new StreamInferenceRequest();
        request.setName("testStream");
        String topic = "face-recognition";

        Response tokenResponse = createResponse(200, "OK", "{\"access_token\": \"dummy-token\"}");
        when(mockCall.execute()).thenReturn(tokenResponse);

        Response streamAttributeResponse =
            createResponse(200, "OK", "{\"message\": \"Attribute updated\"}");
        mockHttpCall(streamAttributeResponse);

        CompletableFuture<BaseResponse> future = zappyAiHttpClient.streamAttribute(request, topic);
        testFutureCompletion(future, "Attribute updated");
    }

    @Test
    void testStopInference_UnsuccessfulResponse() throws Exception {
        String streamName = "nonExistentStream";
        String topic = "face-recognition";

        Response tokenResponse = createResponse(200, "OK", "{\"access_token\": \"dummy-token\"}");
        when(mockCall.execute()).thenReturn(tokenResponse);

        Response stopInferenceResponse =
            createResponse(404, "Not Found", "{\"detail\": \"Stream not found\"}");
        mockHttpCall(stopInferenceResponse);

        CompletableFuture<BaseResponse> future = zappyAiHttpClient.stopInference(streamName, topic);

        assertNotNull(future);
        assertTrue(future.isCompletedExceptionally());

        try {
            future.get(10, TimeUnit.SECONDS);
            fail("Expected an exception to be thrown but none was.");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            assertNotNull(cause);
            assertTrue(cause instanceof HttpClientResponseException);
            assertEquals("Stream not found", ((HttpClientResponseException) cause).getMessage());
        }
    }

    @Test
    void testLoginWithUsernameNull() {
        setCredentials(null, null);
        InitInferenceRequest request = new InitInferenceRequest();
        request.setName("cam1");
        request.setSource("rtsp://127.0.0.1:8554/faces1");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            zappyAiHttpClient.startInference(request, "face-recognition");
        });

        assertEquals("Username cannot be null or empty", exception.getMessage());
    }

    @Test
    void testLoginWithPasswordNull() {
        setCredentials("root", null);
        InitInferenceRequest request = new InitInferenceRequest();
        request.setName("cam1");
        request.setSource("rtsp://127.0.0.1:8554/faces1");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            zappyAiHttpClient.startInference(request, "face-recognition");
        });

        assertEquals("Password cannot be null or empty", exception.getMessage());
    }

    @Test
    void testBuilder_Success() {
        ZappyAiProperties properties = new ZappyAiProperties();
        properties.setEndpoint("http://210.247.245.156:2020/");
        properties.setUsername("root");
        properties.setPassword("root");

        OkHttpClient mockHttpClient = new OkHttpClient();
        ObjectMapper mockObjectMapper = new ObjectMapper();

        ZappyAiHttpClient client = ZappyAiHttpClient.builder()
            .properties(properties)
            .httpClient(mockHttpClient)
            .objectMapper(mockObjectMapper)
            .build();

        assertNotNull(client);
        assertEquals(properties.getEndpoint(), client.getProperties().getEndpoint());
        assertEquals(properties.getUsername(), client.getProperties().getUsername());
    }

    @Test
    void testInitializationOfHttpClientAndObjectMapper() {
        ZappyAiProperties properties = new ZappyAiProperties();
        ZappyAiHttpClient client = ZappyAiHttpClient.builder()
            .properties(properties)
            .build();

        OkHttpClient httpClient = client.getClient();
        ObjectMapper objectMapper = client.getMapper();
        
        assertNotNull(httpClient, "HttpClient should be initialized");
        assertNotNull(objectMapper, "ObjectMapper should be initialized");
    }
}
