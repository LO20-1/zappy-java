package id.zappy.server.lite.service.integration.zappyai;

import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.server.lite.config.properties.ZappyAiProperties;
import id.zappy.server.lite.model.enums.InferenceStatus;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ZappyAiHttpClientTest {

    private MockWebServer mockWebServer;
    private ZappyAiHttpClient zappyAiHttpClient;

    @BeforeEach
    void setUp() throws Exception {
        mockWebServer = new MockWebServer();
        mockWebServer.start();

        ZappyAiProperties properties = mock(ZappyAiProperties.class);
        ObjectMapper objectMapper = new ObjectMapper();
        OkHttpClient httpClient = new OkHttpClient();

        when(properties.getEndpoint()).thenReturn(mockWebServer.url("/").toString());
        when(properties.getUsername()).thenReturn("testUser");
        when(properties.getPassword()).thenReturn("testPass");

        zappyAiHttpClient = new ZappyAiHttpClient(properties, httpClient, objectMapper);
    }

    @AfterEach
    void tearDown() throws Exception {
        mockWebServer.shutdown();
    }


    @Test
    void testStartInference() throws Exception {
        // Set up a mock response for starting inference
        String inferenceResponse = "{\"message\":\"success\"}";
        String tokenResponse = "{\"access_token\":\"token\"}";
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(tokenResponse)
                .addHeader("Content-Type", "application/json"));

        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(inferenceResponse)
                .addHeader("Content-Type", "application/json"));

        InitInferenceRequest initInferenceRequest = new InitInferenceRequest();

        // Customize as needed
        CompletableFuture<BaseResponse> responseFuture = zappyAiHttpClient.startInference(initInferenceRequest);

        BaseResponse response = responseFuture.get();
        assertNotNull(response);
        assertEquals("success", response.getMessage());

        // Validate the request path and method
        mockWebServer.takeRequest();
        HttpUrl requestUrl = mockWebServer.takeRequest().getRequestUrl();
        assertNotNull(requestUrl);
        assertEquals("//inference/init", requestUrl.encodedPath());
    }

    @Test
    void testStopInference() throws Exception {
        // Set up a mock response for stopping inference
        String tokenResponse = "{\"access_token\":\"token\"}";
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(tokenResponse)
                .addHeader("Content-Type", "application/json"));
        String stopInferenceResponse = "{\"message\":\"success\"}";
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(stopInferenceResponse)
                .addHeader("Content-Type", "application/json"));

        CompletableFuture<BaseResponse> responseFuture = zappyAiHttpClient.stopInference("testStream");

        BaseResponse response = responseFuture.get();
        assertNotNull(response);
        assertEquals("success", response.getMessage());

        // Validate the request path and query parameters
        mockWebServer.takeRequest();
        HttpUrl requestUrl = mockWebServer.takeRequest().getRequestUrl();
        assertNotNull(requestUrl);
        assertEquals("//inference/remove", requestUrl.encodedPath());
        assertEquals("testStream", requestUrl.queryParameter("stream_name"));
    }

    @Test
    void testGetInferenceState() throws Exception {
        // Set up a mock response for getting inference state
        String tokenResponse = "{\"access_token\":\"token\"}";
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(tokenResponse)
                .addHeader("Content-Type", "application/json"));
        String inferenceStateResponse = "{\"status\":\"running\"}";
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(inferenceStateResponse)
                .addHeader("Content-Type", "application/json"));

        CompletableFuture<InferenceStateResponse> responseFuture = zappyAiHttpClient.getInferenceState("testStream");

        InferenceStateResponse response = responseFuture.get();
        assertNotNull(response);
        assertEquals(InferenceStatus.RUNNING, response.getStatus());

        // Validate the request path and query parameters
        mockWebServer.takeRequest();
        HttpUrl requestUrl = mockWebServer.takeRequest().getRequestUrl();
        assertNotNull(requestUrl);
        assertEquals("//inference/get-stream", requestUrl.encodedPath());
        assertEquals("testStream", requestUrl.queryParameter("stream_name"));
    }
}