package id.zappy.server;

import id.zappy.server.config.properties.IntegrationProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Zappy server application.
 */
@SpringBootApplication
@EnableConfigurationProperties(IntegrationProperties.class)
public class ZappyServerApplication {

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ZappyServerApplication.class, args);
    }

}
