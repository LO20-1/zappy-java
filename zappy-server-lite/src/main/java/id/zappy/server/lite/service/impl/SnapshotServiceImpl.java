package id.zappy.server.lite.service.impl;


import static id.zappy.server.lite.service.impl.CameraServiceImpl.CAMERA_TOPIC_PATTERN;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.common.util.JpaSortUtils;
import id.zappy.server.lite.config.properties.StorageProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.entity.Snapshot;
import id.zappy.server.lite.exception.ApplicationErrorCode;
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
import id.zappy.server.lite.service.ImageUrlService;
import id.zappy.server.lite.service.SnapshotService;
import io.minio.MinioClient;
import io.minio.UploadObjectArgs;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


/**
 * The type Snapshot service.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class SnapshotServiceImpl implements SnapshotService {

    private final SnapshotMapper snapshotMapper;
    private final ObjectMapper objectMapper;
    private final ImageUrlService imageUrlService;
    private final CameraRepository cameraRepository;
    private final SnapshotRepository snapshotRepository;
    private final ZappyProperties zappyProperties;
    private final MinioClient minioClient;

    @Override
    public BaseValueResponse<SnapshotResponse> findById(Integer id) {
        Snapshot snapshot = snapshotRepository.findById(id)
                .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));

        return BaseValueResponse.<SnapshotResponse>builder()
                .value(this.toResponse(snapshot))
                .build();
    }

    @Override
    public BasePageResponse<SnapshotResponse> search(
            @NotNull SnapshotSearchRequest request, Pageable pageable) {
        Sort orders = JpaSortUtils.mapSortProperties(pageable.getSort(), Map.of(
                "licensePlateValue", "licensePlateValue",
                "capturedOn", "capturedOn",
                "cameraName", "cameraName"
        ));

        orders = orders.and(Sort.by(Sort.Direction.ASC, "id"));
        Pageable custom = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), orders);
        Page<SnapshotSearchProjection> snapshots = snapshotRepository.searchSnapshots(
                Objects.isNull(request.getFrom()) ? null : request.getFrom().atStartOfDay(),
                Objects.isNull(request.getTo()) ? null : request.getTo().atTime(LocalTime.MAX),
                request.getLicensePlateValue(),
                custom
        );

        Page<SnapshotResponse> responses = snapshots.map(this::toResponse);
        return BasePageResponse.build(responses);
    }

    @Override
    public BaseValueResponse<SnapshotResponse> update(
            Integer id, @NotNull SnapshotRequest request) {
        if (request.getConfirmationStatus().equals(ConfirmationStatus.PENDING)) {
            throw new ServiceException("Cannot update snapshot with PENDING confirmation status.",
                    ApplicationErrorCode.BAD_REQUEST);
        }

        Snapshot snapshot = snapshotRepository.findById(id)
                .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
        if (Objects.nonNull(request.getLicensePlateValue())) {
            snapshot.setLicensePlateValue(request.getLicensePlateValue());
        }

        if (Objects.nonNull(request.getConfirmationStatus())
                && !snapshot.getConfirmationStatus().equals(ConfirmationStatus.PENDING)) {
            throw new ServiceException("Cannot update snapshot already altered",
                    ApplicationErrorCode.BAD_REQUEST);
        }

        if (Objects. nonNull(request.getConfirmationStatus())
                && request.getConfirmationStatus().equals(ConfirmationStatus.REJECTED)) {
            snapshot.setConfirmationStatus(request.getConfirmationStatus());
            BaseResponse uploaded = this.uploadMetadata(snapshot);
            log.trace("Uploaded snapshot metadata status: {}", uploaded);
        }

        if (Objects.nonNull(request.getConfirmationStatus())
                && request.getConfirmationStatus().equals(ConfirmationStatus.CONFIRMED)) {
            snapshot.setConfirmationStatus(request.getConfirmationStatus());
        }

        snapshot = snapshotRepository.save(snapshot);
        return BaseValueResponse.<SnapshotResponse>builder()
                .value(this.toResponse(snapshot))
                .build();
    }

    @Override
    public BaseValueResponse<SnapshotResponse> save(
            LicensePlateRecognitionMessage message, String topic) {
        Snapshot snapshot = snapshotMapper.toEntity(message);
        Map<String, Object> inference = objectMapper.convertValue(message, new TypeReference<>() {
        });
        snapshot.setInference(inference);

        // find camera id from a topic
        Pattern pattern = Pattern.compile(CAMERA_TOPIC_PATTERN);
        Matcher matcher = pattern.matcher(topic);
        if (matcher.matches()) {
            Integer cameraId = Integer.parseInt(matcher.group(1));
            snapshot.setCamera(cameraId);
            snapshot = snapshotRepository.save(snapshot);
            return BaseValueResponse.<SnapshotResponse>builder()
                    .value(this.toResponse(snapshot))
                    .build();
        }

        return BaseValueResponse.<SnapshotResponse>builder()
                .success(false)
                .build();
    }

    @Override
    public BaseResponse uploadMetadata(@NotNull Snapshot snapshot) {
        StorageProperties storageProperties = zappyProperties.getStorage();
        Map<String, String> metadata = new HashMap<>();
        metadata.put("source_image", snapshot.getLicensePlateImageUrl());
        metadata.put("corrected_license_plate_reading", snapshot.getLicensePlateValue());

        try {
            Path dir = Files.createTempDirectory("secure-temp-dir");
            File json = Files.createTempFile(dir, "corrected-license-plate", ".json").toFile();
            objectMapper.writeValue(json, metadata);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH:mm:ss.SSSSSS");
            String object = String.format("%s/%s-%s.json", "corrected", UUID.randomUUID(),
                    LocalDateTime.now().format(formatter));

            // Upload the temporary file to MinIO
            minioClient.uploadObject(
                    UploadObjectArgs.builder()
                            .bucket(storageProperties.getBucketName())
                            .object(object)
                            .filename(json.getAbsolutePath())
                            .build()
            );

            Files.delete(json.toPath());
            Files.delete(dir);
            log.info("JSON file uploaded successfully with metadata.");
            return BaseResponse.builder().build();
        } catch (Exception e) {
            log.error("Error occurred", e);
            return BaseResponse.builder().success(false).build();
        }
    }

    @Override
    public BaseValueResponse<SnapshotChartResponse> generateChart(
            @NotNull SnapshotChartRequest request) {
        Map<String, Integer> mappedHours = IntStream.range(0, 24)
                .boxed()
                .collect(Collectors.toMap(
                        i -> String.format("%02d.00", i),
                        i -> 0,
                        (e1, e2) -> e1,
                        TreeMap::new
                ));

        List<SnapshotBarChartProjection> result = snapshotRepository.findChartSnapshot(
                request.getDatetime(), request.getQuery());
        for (SnapshotBarChartProjection chart : result) {
            mappedHours.put(chart.getHour(), chart.getCount());
        }

        SnapshotChartResponse response = SnapshotChartResponse.builder()
                .categories(List.copyOf(mappedHours.keySet()))
                .data(List.copyOf(mappedHours.values()))
                .chartType(request.getChartType())
                .datetime(request.getDatetime())
                .query(request.getQuery())
                .build();

        return BaseValueResponse.<SnapshotChartResponse>builder()
                .value(response)
                .build();
    }

    /**
     * To response snapshot response.
     *
     * @param snapshot the snapshot
     * @return the snapshot response
     */
    public SnapshotResponse toResponse(Snapshot snapshot) {
        SnapshotResponse response = snapshotMapper.toDto(snapshot);
        Integer cameraId = snapshot.getCamera();
        cameraRepository.findById(cameraId).ifPresent(camera ->
                response.setCameraName(camera.getName()));
        response.setReported(Objects.nonNull(snapshot.getReport()));
        response.setVehicleImageUrl(
                imageUrlService.generateVehicleImageUrl(response.getVehicleImageUrl()));
        response.setFullFrameImageUrl(
                imageUrlService.generateFullFrameImageUrl(response.getFullFrameImageUrl()));
        response.setLicensePlateImageUrl(
                imageUrlService.generateLicensePlateImageUrl(response.getLicensePlateImageUrl()));
        return response;
    }

    /**
     * To response snapshot response.
     *
     * @param snapshot the snapshot
     * @return the snapshot response
     */
    public SnapshotResponse toResponse(SnapshotSearchProjection snapshot) {
        SnapshotResponse response = snapshotMapper.toDto(snapshot);
        response.setVehicleImageUrl(
                imageUrlService.generateVehicleImageUrl(response.getVehicleImageUrl()));
        response.setFullFrameImageUrl(
                imageUrlService.generateFullFrameImageUrl(response.getFullFrameImageUrl()));
        response.setLicensePlateImageUrl(
                imageUrlService.generateLicensePlateImageUrl(response.getLicensePlateImageUrl()));
        return response;
    }
}
