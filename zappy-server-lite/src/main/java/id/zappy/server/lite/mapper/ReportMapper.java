package id.zappy.server.lite.mapper;

import id.zappy.server.lite.entity.Camera;
import id.zappy.server.lite.entity.Report;
import id.zappy.server.lite.entity.Snapshot;
import id.zappy.server.lite.model.request.ReportRequest;
import id.zappy.server.lite.model.response.ReportResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * The interface Report mapper.
 */
@Mapper(componentModel = "spring")
public interface ReportMapper {

    /**
     * To entity report.
     *
     * @param request the request
     * @return the report
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cameraName", ignore = true)
    @Mapping(target = "licensePlateValue", ignore = true)
    @Mapping(target = "fullFrameImageUrl", ignore = true)
    @Mapping(target = "vehicleImageUrl", ignore = true)
    @Mapping(target = "licensePlateImageUrl", ignore = true)
    @Mapping(target = "capturedOn", ignore = true)
    @Mapping(target = "reportTags", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    Report toEntity(ReportRequest request);

    /**
     * To entity report.
     *
     * @param s      the snapshot
     * @param c      the camera
     * @param report the report
     * @return the report
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cameraName", source = "c.name")
    @Mapping(target = "description", ignore = true)
    @Mapping(target = "officer", ignore = true)
    @Mapping(target = "reportTags", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "capturedOn", source = "s.capturedOn")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Report toEntity(Snapshot s, Camera c, @MappingTarget Report report);

    /**
     * To dto report response.
     *
     * @param report the report
     * @return the report response
     */
    @Mapping(target = "tags", ignore = true)
    ReportResponse toDto(Report report);

    /**
     * Update report.
     *
     * @param reportRequest the report request
     * @param report        the report
     * @return the report
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cameraName", ignore = true)
    @Mapping(target = "licensePlateValue", ignore = true)
    @Mapping(target = "fullFrameImageUrl", ignore = true)
    @Mapping(target = "vehicleImageUrl", ignore = true)
    @Mapping(target = "licensePlateImageUrl", ignore = true)
    @Mapping(target = "capturedOn", ignore = true)
    @Mapping(target = "reportTags", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Report update(ReportRequest reportRequest, @MappingTarget Report report);

}