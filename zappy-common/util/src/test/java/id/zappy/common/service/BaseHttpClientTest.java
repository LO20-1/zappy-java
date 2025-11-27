package id.zappy.common.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.common.exception.HttpClientException;
import id.zappy.common.exception.HttpClientRequestException;
import id.zappy.common.exception.HttpClientResponseException;
import id.zappy.common.service.integration.zappyai.BaseHttpClient;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpMethod;

@ExtendWith(MockitoExtension.class)
class BaseHttpClientTest {

    @Mock
    private OkHttpClient httpClient;

    @Mock
    private ObjectMapper mapper;

    @InjectMocks
    private TestHttpClient client;

    private MockWebServer mockWebServer;

    @BeforeEach
    void setUp() throws Exception {
        mockWebServer = new MockWebServer();
        mockWebServer.start();
    }

    @AfterEach
    void tearDown() throws Exception {
        mockWebServer.shutdown();
    }

    @Test
    void testExecuteAsync_SuccessfulResponse() throws Exception {
        MockResponse mockResponse = new MockResponse()
            .setResponseCode(200)
            .setBody("{ \"message\": \"Success\" }");
        mockWebServer.enqueue(mockResponse);

        String url = mockWebServer.url("/test").toString();

        when(mapper.writeValueAsString(any())).thenReturn("{\"key\":\"value\"}");

        Call mockCall = mock(Call.class);
        when(httpClient.newCall(any(Request.class))).thenReturn(mockCall);

        doAnswer(invocation -> {
            Callback callback = invocation.getArgument(0);

            Response response = new Response.Builder()
                .request(new Request.Builder().url(url).build())
                .protocol(Protocol.HTTP_1_1)
                .code(200)
                .message("OK")
                .body(ResponseBody.create("{ \"message\": \"Success\" }",
                    MediaType.parse("application/json")))
                .build();

            callback.onResponse(mockCall, response);
            return null;
        }).when(mockCall).enqueue(any(Callback.class));

        CompletableFuture<String> future =
            client.executeAsync(url, HttpMethod.POST, Map.of("key", "value"));
        String result = future.get();

        assertEquals("{ \"message\": \"Success\" }", result);
    }

    @Test
    void testExecuteAsync_UnsuccessfulResponse() {
        MockResponse mockResponse = new MockResponse().setResponseCode(400).setBody("Bad Request");
        mockWebServer.enqueue(mockResponse);

        String url = mockWebServer.url("/test").toString();

        Call mockCall = mock(Call.class);
        when(httpClient.newCall(any(Request.class))).thenReturn(mockCall);

        doAnswer(invocation -> {
            Callback callback = invocation.getArgument(0);
            Response response = new Response.Builder()
                .request(new Request.Builder().url(url).build())
                .protocol(Protocol.HTTP_1_1)
                .code(400)
                .message("Bad Request")
                .body(ResponseBody.create("Bad Request",
                    MediaType.parse("application/json")))
                .build();
            callback.onResponse(mockCall, response);
            return null;
        }).when(mockCall).enqueue(any(Callback.class));

        CompletableFuture<String> future = client.executeAsync(url, HttpMethod.GET, null);

        ExecutionException exception = assertThrows(ExecutionException.class, future::get);
        assertInstanceOf(HttpClientResponseException.class, exception.getCause());
    }

    @Test
    void testExecuteAsync_OnFailure() {
        Call mockCall = mock(Call.class);
        when(httpClient.newCall(any())).thenReturn(mockCall);
        doAnswer(invocation -> {
            Callback callback = invocation.getArgument(0);
            callback.onFailure(mockCall, new IOException("Network failure"));
            return null;
        }).when(mockCall).enqueue(any());

        String url = "http://localhost/failure";

        CompletableFuture<String> future = client.executeAsync(url, HttpMethod.GET, null);

        ExecutionException exception = assertThrows(ExecutionException.class, future::get);
        assertInstanceOf(HttpClientRequestException.class, exception.getCause());
    }

    @Test
    void testCreateRequest_WithBody() throws JsonProcessingException {
        String url = "http://localhost/test";
        HttpMethod method = HttpMethod.POST;
        Object body = Map.of("key", "value");

        when(mapper.writeValueAsString(body)).thenReturn("{\"key\":\"value\"}");

        Request request = client.createRequest(url, method, body);

        assertEquals("POST", request.method());
        assertNotNull(request.body());
        assertEquals(MediaType.get("application/json; charset=utf-8"),
            request.body().contentType());
        assertEquals(url, request.url().toString());
    }

    @Test
    void testCreateRequest_WithoutBody() {
        String url = "http://localhost/test";
        HttpMethod method = HttpMethod.GET;

        Request request = client.createRequest(url, method, null);

        assertEquals("GET", request.method());
        assertNull(request.body());
        assertEquals(url, request.url().toString());
    }

    @Test
    void testAddQueryToUrl() {
        HttpUrl url = HttpUrl.parse("http://localhost/test");
        Map<String, String> params = Map.of("param1", "value1", "param2", "value2");

        assertNotNull(url);
        HttpUrl resultUrl = client.addQueryToUrl(url, params);

        assertEquals(2, resultUrl.querySize());
        assertEquals("value1", resultUrl.queryParameter("param1"));
        assertEquals("value2", resultUrl.queryParameter("param2"));
    }

    @Test
    void testAddQueryToUrl_WithObject() {
        HttpUrl url = HttpUrl.parse("http://localhost/test");
        TestParams params = new TestParams("value1", "value2");

        HttpUrl resultUrl = client.addQueryToUrl(url, params);

        assertEquals(2, resultUrl.querySize());
        assertEquals("value1", resultUrl.queryParameter("param1"));
        assertEquals("value2", resultUrl.queryParameter("param2"));
    }

    @Test
    void testThrowEncapsulatedException_WithCompletionException() {
        ExecutionException executionException = new ExecutionException(
            new CompletionException(new HttpClientException("Test exception")));

        HttpClientException exception = assertThrows(HttpClientException.class, () ->
            BaseHttpClient.throwEncapsulatedException(executionException));
        assertEquals("Test exception", exception.getMessage());
    }

    @Test
    void testThrowEncapsulatedException_WithOtherException() {
        ExecutionException executionException = new ExecutionException(new IOException("IO Error"));

        HttpClientException exception = assertThrows(HttpClientException.class, () ->
            BaseHttpClient.throwEncapsulatedException(executionException));
        assertEquals("Unexpected exception", exception.getMessage());
        assertInstanceOf(IOException.class, exception.getCause());
    }

    static class TestParams {
        private final String param1;
        private final String param2;

        public TestParams(String param1, String param2) {
            this.param1 = param1;
            this.param2 = param2;
        }

        public String getParam1() {
            return param1;
        }

        public String getParam2() {
            return param2;
        }
    }

    static class TestHttpClient extends BaseHttpClient {

        public TestHttpClient(ObjectMapper mapper, OkHttpClient httpClient) {
            super(mapper, httpClient);
        }

        public CompletableFuture<String> executeAsync(String url, HttpMethod method, Object body) {
            return super.executeAsync(url, method, body);
        }

        public HttpUrl addQueryToUrl(HttpUrl url, Map<String, String> params) {
            return super.addQueryToUrl(url, params);
        }

        public HttpUrl addQueryToUrl(HttpUrl url, Object params) {
            return super.addQueryToUrl(url, params);
        }

        public Request createRequest(String url, HttpMethod method, Object body) {
            return super.createRequest(url, method, body);
        }

    }
}
