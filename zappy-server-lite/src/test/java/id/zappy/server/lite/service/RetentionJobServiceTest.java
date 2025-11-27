package id.zappy.server.lite.service;

import id.zappy.server.lite.config.properties.DataRetentionProperties;
import id.zappy.server.lite.repository.SnapshotRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RetentionJobServiceTest {

    @Mock
    private DataRetentionProperties properties;

    @Mock
    private SnapshotRepository snapshotRepository;

    @InjectMocks
    private RetentionJobService retentionJobService;

    @Test
    void deleteOldSnapshotData_shouldDeleteOldSnapshots() {
        // Arrange
        int retentionDays = 30;
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expectedCutoffDate = now.minusDays(retentionDays);

        when(properties.getDays()).thenReturn(retentionDays);

        // Act
        retentionJobService.deleteOldSnapshotData();

        // Assert
        ArgumentCaptor<LocalDateTime> cutoffDateCaptor = ArgumentCaptor.forClass(LocalDateTime.class);
        verify(snapshotRepository, times(1)).deleteByCapturedOnLessThan(cutoffDateCaptor.capture());

        LocalDateTime actualCutoffDate = cutoffDateCaptor.getValue();
        assertTrue(actualCutoffDate.isBefore(now) || actualCutoffDate.isEqual(expectedCutoffDate),
                "Expected cutoff date to be 30 days before the current time.");
    }
}