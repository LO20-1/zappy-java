package id.zappy.server.lite.mapper;

import id.zappy.server.lite.entity.Snapshot;
import id.zappy.server.lite.messaging.LicensePlateRecognitionMessage;
import id.zappy.server.lite.model.projection.SnapshotSearchProjection;
import id.zappy.server.lite.model.response.SnapshotResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * The interface Snapshot mapper.
 */
@Mapper(componentModel = "spring")
public interface SnapshotMapper {

    /**
     * To dto snapshot response.
     *
     * @param snapshot the snapshot
     * @return the snapshot response
     */
    @Mapping(target = "cameraName", ignore = true)
    @Mapping(target = "reported", ignore = true)
    @Mapping(target = "licensePlateConf", expression = "java(Math.round(snapshot.getLicensePlateConf() * 100))")
    SnapshotResponse toDto(Snapshot snapshot);

    /**
     * To dto snapshot response.
     *
     * @param snapshot the snapshot
     * @return the snapshot response
     */
    @Mapping(target = "confirmationStatus", ignore = true)
    @Mapping(target = "licensePlateConf", expression = "java(Math.round(snapshot.getLicensePlateConf() * 100))")
    SnapshotResponse toDto(SnapshotSearchProjection snapshot);

    /**
     * To entity snapshot.
     *
     * @param message the message
     * @return the snapshot
     */
    @Mapping(source = "datetime", target = "capturedOn")
    @Mapping(source = "fullFrameUrl", target = "fullFrameImageUrl")
    @Mapping(target = "confirmationStatus", constant = "PENDING")
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "inference", ignore = true)
    @Mapping(target = "camera", ignore = true)
    @Mapping(target = "report", ignore = true)
    Snapshot toEntity(LicensePlateRecognitionMessage message);

    /**
     * To license plate recognition message license plate recognition message.
     *
     * @param snapshot the snapshot
     * @return the license plate recognition message
     */
    @Mapping(source = "id", target = "snapshotId")
    @Mapping(source = "capturedOn", target = "datetime")
    @Mapping(source = "licensePlateValue", target = "licensePlateValue")
    @Mapping(source = "licensePlateConf", target = "licensePlateConf")
    @Mapping(source = "licensePlateImageUrl", target = "licensePlateImageUrl")
    @Mapping(source = "vehicleImageUrl", target = "vehicleImageUrl")
    @Mapping(source = "fullFrameImageUrl", target = "fullFrameUrl")
    @Mapping(target = "source", ignore = true)
    @Mapping(target = "licensePlateParity", ignore = true)
    @Mapping(target = "licensePlateBBox", ignore = true)
    @Mapping(target = "vehicleTrackerId", ignore = true)
    @Mapping(target = "vehicleType", ignore = true)
    @Mapping(target = "vehicleConf", ignore = true)
    @Mapping(target = "vehicleBBox", ignore = true)
    @Mapping(target = "vehicleColor", ignore = true)
    @Mapping(target = "rois", ignore = true)
    @Mapping(target = "licensePlateInsideVehicleBBox", ignore = true)
    LicensePlateRecognitionMessage toLicensePlateRecognitionMessage(SnapshotResponse snapshot);

}
