package id.zappy.server.lite.config;

import id.zappy.server.lite.config.properties.DataRetentionProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.config.condition.DataRetentionCondition;
import id.zappy.server.lite.repository.SnapshotRepository;
import id.zappy.server.lite.service.RetentionJobService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;

/**
 * The type Data retention config.
 */
@Configuration
public class DataRetentionConfig {

    private final DataRetentionProperties properties;
    private final SnapshotRepository snapshotRepository;

    /**
     * Instantiates a new Data retention config.
     *
     * @param properties         the snapshot properties
     * @param snapshotRepository the snapshot repository
     */
    public DataRetentionConfig(ZappyProperties properties, SnapshotRepository snapshotRepository) {
        this.properties = properties.getDataRetention();
        this.snapshotRepository = snapshotRepository;
    }

    /**
     * Data retention job service retention job service.
     *
     * @return the retention job service
     */
    @Bean
    @Conditional(DataRetentionCondition.class)
    RetentionJobService dataRetentionJobService() {
        return new RetentionJobService(properties, snapshotRepository);
    }
}
