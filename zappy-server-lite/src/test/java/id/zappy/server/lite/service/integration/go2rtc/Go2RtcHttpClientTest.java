package id.zappy.server.lite.service.integration.go2rtc;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.server.lite.config.properties.Go2RtcProperties;
import id.zappy.server.lite.model.response.BaseResponse;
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

class Go2RtcHttpClientTest {

    private MockWebServer mockWebServer;
    private Go2RtcHttpClient go2RtcHttpClient;

    @BeforeEach
    void setUp() throws Exception {
        mockWebServer = new MockWebServer();
        mockWebServer.start();

        Go2RtcProperties properties = mock(Go2RtcProperties.class);
        Go2RtcCredentials credentials = mock(Go2RtcCredentials.class);
        OkHttpClient httpClient = new OkHttpClient();
        ObjectMapper objectMapper = new ObjectMapper();

        when(properties.getEndpoint()).thenReturn(mockWebServer.url("").toString());
        when(credentials.generateSignature()).thenReturn("test_signature");

        go2RtcHttpClient = new Go2RtcHttpClient(properties, httpClient, credentials, objectMapper);
    }

    @AfterEach
    void tearDown() throws Exception {
        mockWebServer.shutdown();
    }

    @Test
    void createStream_shouldReturnBaseResponse() throws Exception {
        // Prepare the mock response
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody("{}") // Empty response for simplicity
        );

        CompletableFuture<BaseResponse> response = go2RtcHttpClient.createStream("testName", "http://testurl.com");

        // Assert the response is a valid BaseResponse
        assertNotNull(response.get());

        // Check the request received by the server
        HttpUrl requestUrl = mockWebServer.takeRequest().getRequestUrl();
        assertNotNull(requestUrl);
        assertEquals("//api/streams", requestUrl.encodedPath());
        assertEquals("testName", requestUrl.queryParameter("name"));
        assertEquals("http://testurl.com", requestUrl.queryParameter("src"));
    }

    @Test
    void deleteStream_shouldReturnBaseResponse() throws Exception {
        // Prepare the mock response
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody("{}") // Empty response for simplicity
        );

        CompletableFuture<BaseResponse> response = go2RtcHttpClient.deleteStream("testName");

        // Assert the response is a valid BaseResponse
        assertNotNull(response.get());

        // Check the request received by the server
        HttpUrl requestUrl = mockWebServer.takeRequest().getRequestUrl();
        assertNotNull(requestUrl);
        assertEquals("//api/streams", requestUrl.encodedPath());
        assertEquals("testName", requestUrl.queryParameter("name"));
    }

    @Test
    void streamInfo_shouldReturnJsonNode() throws Exception {
        // Prepare the mock response
        String jsonResponse = "{\"video\": \"all\", \"audio\": \"all\"}";
        mockWebServer.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody(jsonResponse)
                .addHeader("Content-Type", "application/json")
        );

        CompletableFuture<JsonNode> response = go2RtcHttpClient.streamInfo("testName");

        // Assert the response is a valid JsonNode and contains expected data
        assertNotNull(response.get());
        assertEquals("all", response.get().get("video").asText());
        assertEquals("all", response.get().get("audio").asText());

        // Check the request received by the server
        HttpUrl requestUrl = mockWebServer.takeRequest().getRequestUrl();
        assertNotNull(requestUrl);
        assertEquals("//api/streams", requestUrl.encodedPath());
        assertEquals("testName", requestUrl.queryParameter("src"));
        assertEquals("all", requestUrl.queryParameter("video"));
        assertEquals("all", requestUrl.queryParameter("audio"));
    }
}