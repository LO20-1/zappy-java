package id.zappy.server.lite.config;

import id.zappy.server.lite.config.properties.MessagingProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.messaging.LicensePlateRecognitionPipeline;
import id.zappy.server.lite.messaging.MessageHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * The type Zero mq config.
 */
@Configuration
@RequiredArgsConstructor
public class ZeroMqConfig {

    private final ZappyProperties zappyProperties;
    private final MessagingProperties messagingProperties;

    /**
     * License plate recognition pipeline license plate recognition pipeline.
     *
     * @param messageHandler the message handler
     * @return the license plate recognition pipeline
     */
    @Bean(destroyMethod = "close")
    LicensePlateRecognitionPipeline licensePlateRecognitionPipeline(MessageHandler messageHandler) {
        return new LicensePlateRecognitionPipeline(zappyProperties, messagingProperties, messageHandler);
    }
}