package id.zappy.server.config;


import id.zappy.server.config.properties.IntegrationProperties;
import id.zappy.server.config.properties.ZappyProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * The type Zappy app config.
 */
@Configuration
@EnableConfigurationProperties({
    ZappyProperties.class,
    IntegrationProperties.class
})
public class ZappyAppConfig {
}
