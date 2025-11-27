package id.zappy.server.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.server.config.properties.IntegrationProperties;
import id.zappy.server.config.properties.ZappyAiProperties;
import id.zappy.server.service.integration.zappyai.ZappyAiHttpClient;
import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The type Zappy ai config.
 */
@Configuration
public class ZappyAiConfig {

    private final ZappyAiProperties properties;

    /**
     * Instantiates a new Zappy ai config.
     *
     * @param integrationProps the integration props
     */
    public ZappyAiConfig(IntegrationProperties integrationProps) {
        this.properties = integrationProps.getZappyAi();
    }

    /**
     * Zappy ai http client zappy ai http client.
     *
     * @param client       the ok http client
     * @param objectMapper the object mapper
     * @return the zappy ai http client
     */
    @Bean
    public ZappyAiHttpClient zappyAiHttpClient(OkHttpClient client, ObjectMapper objectMapper) {
        return ZappyAiHttpClient.builder()
            .httpClient(client)
            .objectMapper(objectMapper)
            .properties(properties)
            .build();
    }
}
