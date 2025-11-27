package id.zappy.server.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * The Zappy configuration properties.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "app")
public class ZappyProperties {

    private AuthProperties auth;
    private JwtProperties jwt;
    private ElasticProperties elastic;
    private StorageProperties storage;
    private MessagingProperties messaging;

}
