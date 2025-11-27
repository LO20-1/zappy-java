package id.zappy.common.service.integration.zappyai;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.common.exception.HttpClientException;
import id.zappy.common.exception.HttpClientRequestException;
import id.zappy.common.exception.HttpClientResponseException;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import lombok.RequiredArgsConstructor;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpMethod;


/**
 * The type Base http client.
 */
@RequiredArgsConstructor
public abstract class BaseHttpClient {

    private final ObjectMapper mapper;
    private final OkHttpClient httpClient;


    /**
     * Execute async completable future.
     *
     * @param url    the url
     * @param method the method
     * @param body   the body
     * @return the completable future
     */
    protected CompletableFuture<String> executeAsync(String url, HttpMethod method, Object body) {
        final Request request = createRequest(url, method, body);
        CompletableFuture<String> completableFuture = new CompletableFuture<>();
        httpClient
            .newCall(request)
            .enqueue(
                new Callback() {

                    @Override
                    public void onFailure(@NotNull Call call, @NotNull IOException e) {
                        completableFuture.completeExceptionally(
                            new HttpClientRequestException(e));
                    }

                    @Override
                    public void onResponse(@NotNull Call call, @NotNull Response response) {
                        try {
                            if (response.isSuccessful()) {
                                onSuccessfulResponse(response, completableFuture);
                                return;
                            }

                            onUnsuccessfulResponse(response, completableFuture);
                        } catch (Exception e) {
                            response.close();
                            completableFuture.completeExceptionally(
                                new HttpClientResponseException(
                                    "Failed to process response", e));
                        }

                    }

                });
        return completableFuture;
    }

    /**
     * On successful response.
     *
     * @param response the response
     * @param future   the future
     * @throws IOException the io exception
     */
    protected void onSuccessfulResponse(
        @NotNull Response response, @NotNull CompletableFuture<String> future)
        throws IOException {
        Objects.requireNonNull(response.body());
        String body = response.body().string();
        response.close();
        future.complete(body);
    }

    /**
     * On unsuccessful response.
     *
     * @param response the response
     * @param future   the future
     * @throws IOException the io exception
     */
    protected void onUnsuccessfulResponse(
        @NotNull Response response, @NotNull CompletableFuture<String> future)
        throws IOException {
        response.close();
        future.completeExceptionally(new HttpClientResponseException(
            "Failed to fetch third party"));
    }

    /**
     * Throw encapsulated exception.
     *
     * @param e the e
     * @throws HttpClientException the http client exception
     */
    public static void throwEncapsulatedException(ExecutionException e) throws HttpClientException {
        if (e == null) {
            return;
        }

        Throwable ex = e.getCause();
        if (ex instanceof CompletionException) {
            ex = ex.getCause();
        }
        if (ex instanceof ExecutionException) {
            ex = ex.getCause();
        }

        if (ex instanceof HttpClientException httpClientException) {
            throw httpClientException;
        }

        throw new HttpClientException("Unexpected exception", ex);
    }

    /**
     * Create request request.
     *
     * @param url    the url
     * @param method the method
     * @param body   the body
     * @return the request
     * @throws HttpClientException the http client exception
     */
    protected Request createRequest(String url, HttpMethod method, Object body)
        throws HttpClientException {
        RequestBody requestBody = null;
        String json;
        if (body != null) {
            try {
                json = mapper.writeValueAsString(
                    body);
            } catch (JsonProcessingException e) {
                throw new HttpClientRequestException("Failed to parse request body", e);
            }
            requestBody = RequestBody.create(json,
                MediaType.parse("application/json; charset=utf-8"));
        }

        Request.Builder builder = new Request.Builder();
        builder.url(url);
        builder.headers(this.createHeader(Map.of("Content-Type", "application/json")));
        builder.method(method.toString(), requestBody);
        return builder.build();
    }

    /**
     * Create header headers.
     *
     * @param headers the headers
     * @return the headers
     */
    protected Headers createHeader(Map<String, String> headers) {
        Headers.Builder builder = new Headers.Builder();
        headers.forEach(builder::add);
        return builder.build();
    }

    /**
     * Adds query parameters to an url.
     *
     * @param url    the HttpUrl to add query parameters to
     * @param params a map of query parameter keys and values
     * @return the modified HttpUrl.Builder
     */
    protected HttpUrl addQueryToUrl(HttpUrl url, Map<String, String> params) {
        var builder = url.newBuilder();
        if (params != null) {
            for (Map.Entry<String, String> param : params.entrySet()) {
                builder.addQueryParameter(param.getKey(), param.getValue());
            }
        }

        return builder.build();
    }

    /**
     * Adds query parameters to an HttpUrl object from an object by converting it to a JSON string.
     *
     * @param url    the HttpUrl object to add query parameters to
     * @param params an object to be converted to a JSON string and used as query parameters
     * @return a new HttpUrl object with the added query parameters
     */
    protected HttpUrl addQueryToUrl(HttpUrl url, Object params) {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, String> parsedMap = objectMapper.convertValue(params, new TypeReference<>() {
        });
        var builder = url.newBuilder();
        for (Map.Entry<String, String> entry : parsedMap.entrySet()) {
            if (entry.getValue() != null) {
                builder.addQueryParameter(entry.getKey(), entry.getValue());
            }
        }

        return builder.build();
    }
}
