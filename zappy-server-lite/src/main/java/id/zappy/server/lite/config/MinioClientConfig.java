package id.zappy.server.lite.config;


import id.zappy.server.lite.config.properties.StorageProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.config.condition.DataRetentionCondition;
import io.minio.MinioClient;
import io.minio.SetBucketLifecycleArgs;
import io.minio.messages.Expiration;
import io.minio.messages.LifecycleConfiguration;
import io.minio.messages.LifecycleRule;
import io.minio.messages.RuleFilter;
import io.minio.messages.Status;
import java.time.ZonedDateTime;
import java.util.LinkedList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;


/**
 * The type Minio client config.
 */
@Configuration
@RequiredArgsConstructor
public class MinioClientConfig {

    private static final Logger log = LoggerFactory.getLogger(MinioClientConfig.class);

    private final ZappyProperties props;

    /**
     * Minio client minio client.
     *
     * @param lifecycleConfiguration the lifecycle configuration
     * @return the minio client
     */
    @Bean
    MinioClient minioClient(LifecycleConfiguration lifecycleConfiguration) {
        StorageProperties storageProps = props.getStorage();
        MinioClient client = MinioClient.builder()
                .endpoint(storageProps.getEndpoint())
                .credentials(
                        storageProps.getAccessKey(),
                        storageProps.getSecretKey())
                .build();
        this.setLifecycleConfiguration(client, lifecycleConfiguration);
        return client;
    }

    /**
     * Lifecycle configuration lifecycle configuration.
     *
     * @return the lifecycle configuration
     */
    @Bean
    @Conditional(DataRetentionCondition.class)
    LifecycleConfiguration lifecycleConfiguration() {
        List<LifecycleRule> rules = new LinkedList<>();
        rules.add(
                new LifecycleRule(
                        Status.ENABLED,
                        null,
                        new Expiration((ZonedDateTime) null, 30, null),
                        new RuleFilter(""),
                        "be-data-retention-policy",
                        null,
                        null,
                        null
                )
        );

        return new LifecycleConfiguration(rules);
    }

    /**
     * Empty lifecycle configuration lifecycle configuration.
     *
     * @return the lifecycle configuration
     */
    @Bean
    @ConditionalOnMissingBean(LifecycleConfiguration.class)
    LifecycleConfiguration emptyLifecycleConfiguration() {
        List<LifecycleRule> rules = new LinkedList<>();
        rules.add(
                new LifecycleRule(
                        Status.DISABLED,
                        null,
                        new Expiration((ZonedDateTime) null, 30, null),
                        new RuleFilter(""),
                        "be-data-retention-policy",
                        null,
                        null,
                        null
                )
        );

        return new LifecycleConfiguration(rules);
    }

    /**
     * Sets lifecycle configuration.
     *
     * @param minioClient the minio client
     * @param config      the config
     */
    public void setLifecycleConfiguration(MinioClient minioClient, LifecycleConfiguration config) {
        StorageProperties storageProps = props.getStorage();
        try {
            // Set new lifecycle configuration
            minioClient.setBucketLifecycle(
                    SetBucketLifecycleArgs.builder()
                            .bucket(storageProps.getBucketName())
                            .config(config)
                            .build());
        } catch (Exception e) {
            log.error("Error setting up lifecycle config Minio client", e);
        }
    }

}
