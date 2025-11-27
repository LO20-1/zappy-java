package id.zappy.server.lite.service.integration.go2rtc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.common.service.integration.zappyai.BaseHttpClient;
import id.zappy.server.lite.config.properties.Go2RtcProperties;
import id.zappy.server.lite.exception.HttpClientResponseException;
import id.zappy.server.lite.model.response.BaseResponse;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import org.springframework.http.HttpMethod;


/**
 * The type Go 2 rtc http client.
 */
public class Go2RtcHttpClient extends BaseHttpClient {

    private final Go2RtcProperties properties;
    private final Go2RtcCredentials credentials;
    private final ObjectMapper mapper;

    /**
     * The constant STREAM_ENDPOINT.
     */
    public static final String STREAM_ENDPOINT = "/api/streams";
    /**
     * The constant ERROR_PARSE_HTTP_URL.
     */
    public static final String ERROR_PARSE_HTTP_URL = "Error parse http url create stream";

    /**
     * Instantiates a new Go 2 rtc http client.
     *
     * @param properties  the properties
     * @param httpClient  the http client
     * @param credentials the credentials
     * @param mapper      the mapper
     */
    public Go2RtcHttpClient(
        Go2RtcProperties properties,
        OkHttpClient httpClient,
        Go2RtcCredentials credentials,
        ObjectMapper mapper) {
        super(mapper, httpClient);
        this.properties = properties;
        this.credentials = credentials;
        this.mapper = mapper;
    }

    @Override
    protected Headers createHeader(Map<String, String> headers) {
        Headers.Builder builder = new Headers.Builder();
        builder.add("Authorization", credentials.generateSignature());
        builder.add("Content-Type", "application/json");
        return builder.build();
    }

    /**
     * Create stream completable future.
     *
     * @param name the name
     * @param url  the url
     * @return the completable future
     */
    public CompletableFuture<BaseResponse> createStream(String name, String url) {
        HttpUrl httpUrl = HttpUrl.parse(properties.getEndpoint() + STREAM_ENDPOINT);
        Objects.requireNonNull(httpUrl, ERROR_PARSE_HTTP_URL);
        httpUrl = this.addQueryToUrl(httpUrl, Map.of(
            "name", name,
            "src", url
        ));

        return this.executeAsync(httpUrl.toString(), HttpMethod.PUT, new byte[] {})
            .thenApply(response -> BaseResponse.builder().build());
    }

    /**
     * Delete stream completable future.
     *
     * @param name the name
     * @return the completable future
     */
    public CompletableFuture<BaseResponse> deleteStream(String name) {
        HttpUrl httpUrl = HttpUrl.parse(properties.getEndpoint() + STREAM_ENDPOINT);
        Objects.requireNonNull(httpUrl, ERROR_PARSE_HTTP_URL);
        httpUrl = this.addQueryToUrl(httpUrl, Map.of(
            "name", name
        ));

        return this.executeAsync(httpUrl.toString(), HttpMethod.DELETE, new byte[] {})
            .thenApply(response -> BaseResponse.builder().build());
    }

    /**
     * Stream info completable future.
     *
     * @param name the name
     * @return the completable future
     */
    public CompletableFuture<JsonNode> streamInfo(String name) {
        HttpUrl httpUrl = HttpUrl.parse(properties.getEndpoint() + STREAM_ENDPOINT);
        Objects.requireNonNull(httpUrl, ERROR_PARSE_HTTP_URL);
        httpUrl = this.addQueryToUrl(httpUrl, Map.of(
            "src", name,
            "video", "all",
            "audio", "all"));

        return this.executeAsync(httpUrl.toString(), HttpMethod.GET, null)
            .thenApply(response -> {
                try {
                    return mapper.readValue(response, JsonNode.class);
                } catch (JsonProcessingException e) {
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
        private Go2RtcProperties properties;
        private OkHttpClient httpClient;
        private Go2RtcCredentials credentials;
        private ObjectMapper objectMapper;

        /**
         * Properties builder.
         *
         * @param properties the properties
         * @return the builder
         */
        public Builder properties(Go2RtcProperties properties) {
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
         * Credentials builder.
         *
         * @param username the username
         * @param password the password
         * @return the builder
         */
        public Builder credentials(String username, String password) {
            this.credentials = new Go2RtcCredentials(username, password);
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
         * Build go 2 rtc http client.
         *
         * @return the go 2 rtc http client
         */
        public Go2RtcHttpClient build() {
            if (this.httpClient == null) {
                this.httpClient = new OkHttpClient();
            }

            if (this.objectMapper == null) {
                this.objectMapper = new ObjectMapper();
            }

            return new Go2RtcHttpClient(properties, httpClient, credentials, objectMapper);
        }

    }
}
