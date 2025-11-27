package id.zappy.server;

import static org.junit.jupiter.api.Assertions.assertTrue;
import id.zappy.server.config.ElasticBeanConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(ElasticBeanConfig.class)
class ZappyServerApplicationTests {
    @Test
    void contextLoads() {
        assertTrue(true);
    }
}