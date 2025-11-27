package id.zappy.server.lite.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.server.lite.config.properties.StorageProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.entity.Snapshot;
import id.zappy.server.lite.exception.ServiceException;
import id.zappy.server.lite.mapper.SnapshotMapper;
import id.zappy.server.lite.messaging.LicensePlateRecognitionMessage;
import id.zappy.server.lite.model.enums.ConfirmationStatus;
import id.zappy.server.lite.model.projection.SnapshotBarChartProjection;
import id.zappy.server.lite.model.projection.SnapshotSearchProjection;
import id.zappy.server.lite.model.request.SnapshotChartRequest;
import id.zappy.server.lite.model.request.SnapshotRequest;
import id.zappy.server.lite.model.request.SnapshotSearchRequest;
import id.zappy.server.lite.model.response.BasePageResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.SnapshotChartResponse;
import id.zappy.server.lite.model.response.SnapshotResponse;
import id.zappy.server.lite.repository.CameraRepository;
import id.zappy.server.lite.repository.SnapshotRepository;
import id.zappy.server.lite.service.impl.SnapshotServiceImpl;
import io.minio.MinioClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SnapshotServiceTest {

    @InjectMocks
    private SnapshotServiceImpl snapshotService;

    @Mock
    private SnapshotMapper snapshotMapper;

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private ImageUrlService imageUrlService;

    @Mock
    private CameraRepository cameraRepository;

    @Mock
    private SnapshotRepository snapshotRepository;

    @Mock
    private ZappyProperties zappyProperties;

    @Mock
    private MinioClient minioClient;

    private Snapshot snapshot;

    @BeforeEach
    void setUp() {
        snapshot = new Snapshot();
        snapshot.setId(1);
        snapshot.setLicensePlateValue("ABC123");
        snapshot.setCamera(1);
    }

    @Test
    void testFindById_SnapshotExists() {
        when(snapshotRepository.findById(1)).thenReturn(Optional.of(snapshot));
        when(snapshotMapper.toDto(snapshot)).thenReturn(new SnapshotResponse());

        BaseValueResponse<SnapshotResponse> response = snapshotService.findById(1);

        assertNotNull(response);
        assertNotNull(response.getValue());
        verify(snapshotRepository).findById(1);
    }

    @Test
    void testFindById_SnapshotNotFound() {
        when(snapshotRepository.findById(1)).thenReturn(Optional.empty());

        assertThrows(ServiceException.class, () -> snapshotService.findById(1));
    }

    @Test
    void testSearch() {
        SnapshotSearchRequest request = new SnapshotSearchRequest();
        Pageable pageable = PageRequest.of(0, 10);
        SnapshotSearchProjection projection = mock(SnapshotSearchProjection.class);

        when(snapshotRepository.searchSnapshots(any(), any(), any(), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(projection)));
        when(snapshotMapper.toDto(projection)).thenReturn(new SnapshotResponse());

        BasePageResponse<SnapshotResponse> response = snapshotService.search(request, pageable);

        assertNotNull(response);
        assertFalse(response.getContent().isEmpty());
        verify(snapshotRepository).searchSnapshots(any(), any(), any(), any(Pageable.class));
    }

    @Test
    void testUpdate_SnapshotExists() {
        SnapshotRequest request = new SnapshotRequest();
        request.setLicensePlateValue("XYZ789");
        request.setConfirmationStatus(ConfirmationStatus.CONFIRMED);

        snapshot.setConfirmationStatus(ConfirmationStatus.PENDING);
        when(snapshotRepository.findById(1)).thenReturn(Optional.of(snapshot));
        when(snapshotRepository.save(any(Snapshot.class))).thenReturn(snapshot);
        when(snapshotMapper.toDto(snapshot)).thenReturn(new SnapshotResponse());

        BaseValueResponse<SnapshotResponse> response = snapshotService.update(1, request);

        assertNotNull(response);
        assertEquals("XYZ789", snapshot.getLicensePlateValue());
        verify(snapshotRepository).save(snapshot);
    }

    @Test
    void testUpdate_SnapshotNotFound() {
        SnapshotRequest request = new SnapshotRequest();
        request.setConfirmationStatus(ConfirmationStatus.CONFIRMED);

        when(snapshotRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(ServiceException.class, () -> snapshotService.update(1, request));
    }

    @Test
    void testUpdate_ConfirmationStatusPending() {
        SnapshotRequest request = new SnapshotRequest();
        request.setConfirmationStatus(ConfirmationStatus.PENDING);

        assertThrows(ServiceException.class, () -> snapshotService.update(1, request));
    }

    @Test
    void testSave() {
        LicensePlateRecognitionMessage message = new LicensePlateRecognitionMessage();
        String topic = "zappy.license_plate_recognition.1";

        when(snapshotMapper.toEntity(message)).thenReturn(snapshot);
        when(snapshotRepository.save(snapshot)).thenReturn(snapshot);
        when(snapshotMapper.toDto(snapshot)).thenReturn(new SnapshotResponse());

        BaseValueResponse<SnapshotResponse> response = snapshotService.save(message, topic);

        assertNotNull(response);
        assertNotNull(response.getValue());
        verify(snapshotRepository).save(snapshot);
    }

    @Test
    void testSave_InvalidTopic() {
        LicensePlateRecognitionMessage message = new LicensePlateRecognitionMessage();
        String topic = "camera/invalid";

        when(snapshotMapper.toEntity(message)).thenReturn(snapshot);
        BaseValueResponse<SnapshotResponse> response = snapshotService.save(message, topic);

        assertFalse(response.getSuccess());
    }

    @Test
    void testUploadMetadata_Success() throws Exception {
        StorageProperties storageProperties = new StorageProperties();
        storageProperties.setBucketName("test-bucket");
        when(zappyProperties.getStorage()).thenReturn(storageProperties);
        when(minioClient.uploadObject(any())).thenReturn(null);

        BaseResponse response = snapshotService.uploadMetadata(snapshot);

        assertNotNull(response);
        assertTrue(response.getSuccess());
        verify(minioClient).uploadObject(any());
    }

    @Test
    void testUploadMetadata_Error() throws Exception {
        StorageProperties storageProperties = new StorageProperties();
        storageProperties.setBucketName("test-bucket");
        when(zappyProperties.getStorage()).thenReturn(storageProperties);
        doThrow(new RuntimeException()).when(minioClient).uploadObject(any());

        BaseResponse response = snapshotService.uploadMetadata(snapshot);

        assertNotNull(response);
        assertFalse(response.getSuccess());
    }

    @Test
    void testGenerateChart() {
        SnapshotChartRequest request = new SnapshotChartRequest();
        request.setDatetime(LocalDate.from(LocalDateTime.now()));
        request.setQuery("some-query");

        SnapshotBarChartProjection chartProjection = mock(SnapshotBarChartProjection.class);
        when(chartProjection.getHour()).thenReturn("00.00");
        when(chartProjection.getCount()).thenReturn(10);

        when(snapshotRepository.findChartSnapshot(any(), any()))
                .thenReturn(List.of(chartProjection));

        BaseValueResponse<SnapshotChartResponse> response = snapshotService.generateChart(request);

        assertNotNull(response);
        assertNotNull(response.getValue());
        assertEquals("00.00", response.getValue().getCategories().get(0));
        assertEquals(10, response.getValue().getData().get(0));
        verify(snapshotRepository).findChartSnapshot(any(), any());
    }
}