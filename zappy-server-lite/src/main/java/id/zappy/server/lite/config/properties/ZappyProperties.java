package id.zappy.server.lite.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * The type Zappy properties.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "app")
public class ZappyProperties {

    private AuthProperties auth;
    private JwtProperties jwt;
    private StorageProperties storage;
    private IntegrationProperties integration;
    private CameraProperties camera;
    private DataRetentionProperties dataRetention;

}
