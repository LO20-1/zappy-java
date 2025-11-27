package id.zappy.server.lite.service;

import id.zappy.server.lite.config.properties.DataRetentionProperties;
import id.zappy.server.lite.repository.SnapshotRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;


/**
 * The type Retention job service.
 */
@RequiredArgsConstructor
public class RetentionJobService {

    private final DataRetentionProperties properties;
    private final SnapshotRepository snapshotRepository;

    /**
     * Delete old snapshot data.
     */
    @Scheduled(cron = "${app.data-retention.cron-expression}")
    public void deleteOldSnapshotData() {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(properties.getDays());
        snapshotRepository.deleteByCapturedOnLessThan(cutoffDate);
    }

}
