package id.zappy.server.service.integration.zappyai;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import id.zappy.common.exception.HttpClientResponseException;
import id.zappy.common.service.integration.zappyai.BaseHttpClient;
import id.zappy.server.config.properties.ZappyAiProperties;
import id.zappy.server.model.request.integration.zappyai.InitInferenceRequest;
import id.zappy.server.model.request.integration.zappyai.StreamInferenceRequest;
import id.zappy.server.model.response.BaseResponse;
import id.zappy.server.model.response.integration.zappyai.AiBaseResponse;
import id.zappy.server.model.response.integration.zappyai.ErrorResponse;
import id.zappy.server.model.response.integration.zappyai.TokenResponse;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import lombok.Getter;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpMethod;


/**
 * The type Zappy AI http client.
 */
public class ZappyAiHttpClient extends BaseHttpClient {

    @Getter
    private final ZappyAiProperties properties;
    @Getter
    private final ObjectMapper mapper;
    @Getter
    private final OkHttpClient client;

    public static final String URL_FORMAT = "%s%s%s";

    private Cache<String, String> tokenCache;

    /**
     * Init.
     */
    @PostConstruct
    public void init() {
        tokenCache = CacheBuilder.newBuilder()
            .maximumSize(1)
            .expireAfterWrite(1, TimeUnit.DAYS)
            .build();
    }

    /**
     * Instantiates a new Zappy AI http client.
     *
     * @param properties the properties
     * @param httpClient the http client
     * @param mapper     the mapper
     */
    public ZappyAiHttpClient(ZappyAiProperties properties,
                             OkHttpClient httpClient, ObjectMapper mapper) {
        super(mapper, httpClient);
        this.properties = properties;
        this.mapper = mapper;
        this.client = httpClient;
    }

    @Override
    protected void onUnsuccessfulResponse(
        @NotNull Response response, @NotNull CompletableFuture<String> future)
        throws IOException {
        Objects.requireNonNull(response.body());
        String body = response.body().string();
        response.close();
        ErrorResponse errorResponse = mapper.readValue(body, ErrorResponse.class);
        future.completeExceptionally(new HttpClientResponseException(
            errorResponse.getDetail(), null));
    }

    @Override
    protected Headers createHeader(Map<String, String> headers) {
        Headers.Builder builder = new Headers.Builder();
        builder.add("Authorization", String.format("Bearer %s",
            this.generateOrCacheToken(properties.getUsername(), properties.getPassword())));
        builder.add("Content-Type", "application/json");
        return builder.build();
    }

    private String generateOrCacheToken(String username, String password) {
        try {
            return tokenCache.get("access_token", () -> {
                String token = this.login(username, password);
                Objects.requireNonNull(token);
                return token;
            });
        } catch (Exception e) {
            return this.login(username, password);
        }
    }

    private String login(String username, String password) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }

        RequestBody formBody = new FormBody.Builder()
            .add("grant_type", "password")
            .add("username", username)
            .add("password", password)
            .add("scope", "")
            .add("client_id", "")
            .add("client_secret", "")
            .build();

        Request request = new Request.Builder()
            .url(String.format("%s%s", properties.getEndpoint(), "/token"))
            .post(formBody)
            .addHeader("Accept", "application/json")
            .addHeader("Content-Type", "application/x-www-form-urlencoded")
            .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }

            Objects.requireNonNull(response.body());
            TokenResponse tokenResponse = mapper.readValue(
                response.body().string(), TokenResponse.class);
            return tokenResponse.getAccessToken();
        } catch (IOException e) {
            return null;
        }
    }


    /**
     * Start inference completable future.
     *
     * @param request the request
     * @return the completable future
     */
    public CompletableFuture<BaseResponse> startInference(InitInferenceRequest request,
                                                          String topic) {
        String url = String.format(URL_FORMAT,
            properties.getEndpoint(), topic, "/init");
        return this.executeAsync(url, HttpMethod.POST, request)
            .thenApply(response -> {
                try {
                    return mapper.readValue(response, AiBaseResponse.class);
                } catch (IOException e) {
                    throw new HttpClientResponseException(e);
                }
            });
    }

    /**
     * Stop inference completable future.
     *
     * @param streamName the stream name
     * @return the completable future
     */
    public CompletableFuture<BaseResponse> stopInference(String streamName, String topic) {
        String url = String.format(URL_FORMAT,
            properties.getEndpoint(), topic, "/stop");
        HttpUrl httpUrl = HttpUrl.parse(url);
        Objects.requireNonNull(httpUrl);
        httpUrl = this.addQueryToUrl(httpUrl, Map.of("name", streamName));
        return this.executeAsync(httpUrl.toString(), HttpMethod.POST, new byte[] {})
            .thenApply(response -> {
                try {
                    return mapper.readValue(response, AiBaseResponse.class);
                } catch (IOException e) {
                    throw new HttpClientResponseException(e);
                }
            });
    }

    /**
     * Stream attribute completable future.
     *
     * @param request the request
     * @return the inference state
     */
    public CompletableFuture<BaseResponse> streamAttribute(
        StreamInferenceRequest request, String topic) {
        String url = String.format(URL_FORMAT,
            properties.getEndpoint(), topic, "/stream-attribute");
        return this.executeAsync(url, HttpMethod.POST, request)
            .thenApply(response -> {
                try {
                    return mapper.readValue(response, AiBaseResponse.class);
                } catch (IOException e) {
                    throw new HttpClientResponseException(e);
                }
            });
    }

    /**
     * Builder builder.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * The type Builder.
     */
    public static final class Builder {
        private ZappyAiProperties properties;
        private OkHttpClient httpClient;
        private ObjectMapper objectMapper;

        /**
         * Properties builder.
         *
         * @param properties the properties
         * @return the builder
         */
        public Builder properties(ZappyAiProperties properties) {
            this.properties = properties;
            return this;
        }

        /**
         * Http client builder.
         *
         * @param httpClient the http client
         * @return the builder
         */
        public Builder httpClient(OkHttpClient httpClient) {
            this.httpClient = httpClient;
            return this;
        }

        /**
         * Object mapper builder.
         *
         * @param objectMapper the object mapper
         * @return the builder
         */
        public Builder objectMapper(ObjectMapper objectMapper) {
            this.objectMapper = objectMapper;
            return this;
        }

        /**
         * Build zappy ai http client.
         *
         * @return the zappy AI http client
         */
        public ZappyAiHttpClient build() {
            if (this.httpClient == null) {
                this.httpClient = new OkHttpClient();
            }

            if (this.objectMapper == null) {
                this.objectMapper = new ObjectMapper();
            }

            return new ZappyAiHttpClient(properties, httpClient, objectMapper);
        }

    }
}
