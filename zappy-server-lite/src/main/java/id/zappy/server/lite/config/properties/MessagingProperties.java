package id.zappy.server.lite.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;


/**
 * The type Messaging properties.
 */
@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "app.messaging")
public class MessagingProperties {

    private String aiTcpEndpoint;

}
