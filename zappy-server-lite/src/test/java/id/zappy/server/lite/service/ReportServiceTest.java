package id.zappy.server.lite.service;

import id.zappy.server.lite.entity.Camera;
import id.zappy.server.lite.entity.Report;
import id.zappy.server.lite.entity.Snapshot;
import id.zappy.server.lite.exception.ApplicationErrorCode;
import id.zappy.server.lite.exception.ServiceException;
import id.zappy.server.lite.mapper.ReportMapper;
import id.zappy.server.lite.mapper.TagMapper;
import id.zappy.server.lite.model.request.ReportRequest;
import id.zappy.server.lite.model.request.ReportSearchRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BasePageResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.ReportResponse;
import id.zappy.server.lite.repository.CameraRepository;
import id.zappy.server.lite.repository.ReportRepository;
import id.zappy.server.lite.repository.ReportTagRepository;
import id.zappy.server.lite.repository.SnapshotRepository;
import id.zappy.server.lite.repository.TagRepository;
import id.zappy.server.lite.service.impl.ReportServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReportServiceTest {

    @Mock
    private CameraRepository cameraRepository;

    @Mock
    private ReportRepository reportRepository;

    @Mock
    private SnapshotRepository snapshotRepository;

    @Mock
    private TagRepository tagRepository;

    @Mock
    private ReportTagRepository reportTagRepository;

    @Mock
    private ReportMapper reportMapper;

    @Mock
    private TagMapper tagMapper;

    @Mock
    private ImageUrlService imageUrlService;

    @InjectMocks
    private ReportServiceImpl reportService;



    @Test
    void findAll_shouldReturnListOfReports() {
        // Arrange
        Report report = new Report();
        when(reportRepository.findAll()).thenReturn(List.of(report));
        when(reportMapper.toDto(report)).thenReturn(ReportResponse.builder().build());

        // Act
        BaseListResponse<ReportResponse> result = reportService.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getList().size());
        verify(reportRepository, times(1)).findAll();
    }

    @Test
    void findById_shouldReturnReport() {
        // Arrange
        Report report = new Report();
        when(reportRepository.findById(anyInt())).thenReturn(Optional.of(report));
        when(reportMapper.toDto(report)).thenReturn(ReportResponse.builder().build());

        // Act
        BaseValueResponse<ReportResponse> result = reportService.findById(1);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getValue());
        verify(reportRepository, times(1)).findById(1);
    }

    @Test
    void findById_shouldThrowExceptionWhenNotFound() {
        // Arrange
        when(reportRepository.findById(anyInt())).thenReturn(Optional.empty());

        // Act & Assert
        ServiceException exception = assertThrows(ServiceException.class, () -> reportService.findById(1));
        assertEquals(ApplicationErrorCode.ITEM_NOT_FOUND, exception.getErrorCode());
    }

    @Test
    void save_shouldSaveReportAndTags() {
        // Arrange
        ReportRequest request = ReportRequest.builder()
                .snapshotId(1)
                .build();
        Snapshot snapshot = new Snapshot();
        Camera camera = new Camera();
        camera.setId(1);
        snapshot.setCamera(camera.getId());
        Report report = new Report();
        report.setVehicleImageUrl("vehicle-url");
        report.setLicensePlateImageUrl("license-plate-url");
        report.setFullFrameImageUrl("full-frame-url");
        snapshot.setReport(report);

        when(snapshotRepository.findByIdAndUnreported(request.getSnapshotId())).thenReturn(Optional.of(snapshot));
        when(cameraRepository.findById(camera.getId())).thenReturn(Optional.of(camera));
        when(reportMapper.toEntity(any(ReportRequest.class))).thenReturn(report);
        when(reportMapper.toEntity(any(Snapshot.class), any(Camera.class), any(Report.class))).thenReturn(report);
        when(reportRepository.save(any(Report.class))).thenReturn(report);
        when(reportMapper.toDto(any(Report.class))).thenReturn(mock(ReportResponse.class));

        // Act
        BaseValueResponse<ReportResponse> result = reportService.save(request);

        // Assert
        assertNotNull(result);
        verify(reportRepository, times(1)).save(report);
        verify(snapshotRepository, times(1)).save(snapshot);
    }

    @Test
    void deleteById_shouldDeleteReportAndTags() {
        // Arrange
        Report report = new Report();
        when(reportRepository.findById(anyInt())).thenReturn(Optional.of(report));

        // Act
        BaseResponse result = reportService.deleteById(1);

        // Assert
        assertNotNull(result);
        verify(reportTagRepository, times(1)).deleteByReport(report);
        verify(reportRepository, times(1)).delete(report);
    }

    @Test
    void search_shouldReturnPageOfReports() {
        // Arrange
        ReportSearchRequest searchRequest = new ReportSearchRequest();
        Report report = new Report();
        Pageable pageable = PageRequest.of(0, 10, Sort.by("licensePlateValue"));
        Page<Report> page = new PageImpl<>(List.of(report), pageable, 1);
        when(reportRepository.search(any(ReportSearchRequest.class), any(Pageable.class))).thenReturn(page);
        when(reportMapper.toDto(report)).thenReturn(ReportResponse.builder().build());

        // Act
        BasePageResponse<ReportResponse> result = reportService.search(searchRequest, pageable);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        verify(reportRepository, times(1)).search(eq(searchRequest), any(Pageable.class));
    }
}