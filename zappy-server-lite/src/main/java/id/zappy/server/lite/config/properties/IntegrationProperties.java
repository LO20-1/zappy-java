package id.zappy.server.lite.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;


/**
 * The type Integration properties.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "app.integration")
public class IntegrationProperties {

    private Go2RtcProperties go2rtc;
    private ZappyAiProperties zappyAi;
    private ImageProxyProperties imageProxy;

}
