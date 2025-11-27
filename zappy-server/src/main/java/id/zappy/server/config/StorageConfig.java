package id.zappy.server.config;

import id.zappy.common.service.StorageService;
import id.zappy.server.config.properties.StorageProperties;
import id.zappy.server.config.properties.ZappyProperties;
import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Object storage config.
 */
@Configuration
@RequiredArgsConstructor
public class StorageConfig {

    private final ZappyProperties props;

    @Bean
    MinioClient minioClient() {
        StorageProperties storageProps = props.getStorage();
        return MinioClient.builder()
            .endpoint(storageProps.getEndpoint())
            .credentials(
                storageProps.getAccessKey(),
                storageProps.getSecretKey())
            .build();
    }

    @Bean
    StorageService storageService(MinioClient minioClient) {
        return new StorageService(minioClient,
            props.getStorage().getBucketName());
    }
}
