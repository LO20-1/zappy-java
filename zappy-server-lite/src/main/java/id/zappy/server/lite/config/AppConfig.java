package id.zappy.server.lite.config;

import static org.springframework.data.web.config.EnableSpringDataWebSupport.PageSerializationMode.VIA_DTO;

import id.zappy.server.lite.config.properties.IntegrationProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.data.web.config.EnableSpringDataWebSupport;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * The type App config.
 */
@Configuration
@EnableScheduling
@EnableConfigurationProperties(value = {ZappyProperties.class, IntegrationProperties.class})
@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)
public class AppConfig {

    /**
     * Task executor task executor.
     *
     * @return the task executor
     */
    @Bean
    TaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5);
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(25);
        executor.setThreadNamePrefix("Zappy-Thread-");
        executor.initialize();
        return executor;
    }

}
