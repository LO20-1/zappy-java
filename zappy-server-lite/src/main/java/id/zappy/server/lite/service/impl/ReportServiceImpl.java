package id.zappy.server.lite.service.impl;

import id.zappy.common.util.JpaSortUtils;
import id.zappy.server.lite.entity.Camera;
import id.zappy.server.lite.entity.Report;
import id.zappy.server.lite.entity.ReportTag;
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
import id.zappy.server.lite.service.ImageUrlService;
import id.zappy.server.lite.service.ReportService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * The type Report service.
 */
@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final CameraRepository cameraRepository;
    private final ReportRepository reportRepository;
    private final SnapshotRepository snapshotRepository;
    private final TagRepository tagRepository;
    private final ReportTagRepository reportTagRepository;
    private final ReportMapper reportMapper;
    private final TagMapper tagMapper;
    private final ImageUrlService imageUrlService;

    @Override
    public BaseListResponse<ReportResponse> findAll() {
        List<Report> reports = reportRepository.findAll();
        List<ReportResponse> responses = reports.stream()
                .map(this::toResponse)
                .toList();

        return BaseListResponse.<ReportResponse>builder()
                .list(responses)
                .build();
    }

    @Override
    public BaseValueResponse<ReportResponse> findById(Integer id) {
        Report report = this.findByIdOrElseThrowException(id);
        return BaseValueResponse.<ReportResponse>builder()
                .value(this.toResponse(report))
                .build();
    }

    @Override
    @Transactional
    public BaseValueResponse<ReportResponse> save(ReportRequest request) {
        Snapshot snapshot = snapshotRepository.findByIdAndUnreported(request.getSnapshotId())
                .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
        Camera camera = cameraRepository.findById(snapshot.getCamera())
                .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
        Report report = reportMapper.toEntity(request);
        report = reportMapper.toEntity(snapshot, camera, report);
        report = reportRepository.save(report);
        snapshot.setReport(report);
        snapshotRepository.save(snapshot);

        List<ReportTag> reportTags = this.findReportTags(request.getTagIds(), report);
        reportTags = reportTagRepository.saveAll(reportTags);
        report.setReportTags(reportTags);

        return BaseValueResponse.<ReportResponse>builder()
                .value(this.toResponse(report))
                .build();
    }

    @Override
    @Transactional
    public BaseResponse deleteById(Integer id) {
        Report report = this.findByIdOrElseThrowException(id);
        reportTagRepository.deleteByReport(report);
        reportRepository.delete(report);
        return BaseResponse.builder().build();
    }

    @Override
    public BasePageResponse<ReportResponse> search(ReportSearchRequest request, Pageable pageable) {
        Sort orders = JpaSortUtils.mapSortProperties(pageable.getSort(), Map.of(
                "licensePlateValue", "(r.licensePlateValue)",
                "description", "(r.description)",
                "officer", "(r.officer)"
        ));

        Pageable custom = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), orders);
        Page<Report> searched = reportRepository.search(request, custom);
        Page<ReportResponse> responses = searched.map(this::toResponse);
        return BasePageResponse.build(responses);
    }

    private Report findByIdOrElseThrowException(Integer id) {
        return reportRepository.findById(id)
                .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
    }

    @NotNull
    private List<ReportTag> findReportTags(List<Integer> tagIds, Report report) {
        List<ReportTag> reportTags = new ArrayList<>();
        tagRepository.findAllById(tagIds).forEach(tag -> {
            ReportTag reportTag = new ReportTag();
            reportTag.setTag(tag);
            reportTag.setReport(report);
            reportTags.add(reportTag);
        });

        return reportTags;
    }

    @NotNull
    private ReportResponse toResponse(Report report) {
        ReportResponse response = reportMapper.toDto(report);
        response.setVehicleImageUrl(
                imageUrlService.generateVehicleImageUrl(report.getVehicleImageUrl()));
        response.setFullFrameImageUrl(
                imageUrlService.generateFullFrameImageUrl(report.getFullFrameImageUrl()));
        response.setLicensePlateImageUrl(
                imageUrlService.generateLicensePlateImageUrl(report.getLicensePlateImageUrl()));
        response.setTags(report.getReportTags().stream()
                .map(reportTag -> tagMapper.toDto(reportTag.getTag()))
                .toList());
        return response;
    }
}
