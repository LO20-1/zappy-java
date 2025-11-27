package id.zappy.server.lite.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.server.lite.config.properties.Go2RtcProperties;
import id.zappy.server.lite.config.properties.IntegrationProperties;
import id.zappy.server.lite.service.integration.go2rtc.Go2RtcHttpClient;
import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The type Go 2 rtc config.
 */
@Configuration
public class Go2RtcConfig {

    private final Go2RtcProperties properties;

    /**
     * Instantiates a new Go 2 rtc config.
     *
     * @param integrationProps the integration props
     */
    public Go2RtcConfig(IntegrationProperties integrationProps) {
        this.properties = integrationProps.getGo2rtc();
    }

    /**
     * Go 2 rtc http client go 2 rtc http client.
     *
     * @param client       the ok http client
     * @param objectMapper the object mapper
     * @return the go 2 rtc http client
     */
    @Bean
    Go2RtcHttpClient go2RtcHttpClient(OkHttpClient client, ObjectMapper objectMapper) {
        return Go2RtcHttpClient.builder()
                .httpClient(client)
                .objectMapper(objectMapper)
                .credentials(properties.getUsername(), properties.getPassword())
                .properties(properties)
                .build();
    }
}
