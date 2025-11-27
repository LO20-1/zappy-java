package id.zappy.server.lite.model.projection;

import java.time.LocalDateTime;

/**
 * Projection for {@link id.zappy.server.lite.entity.Snapshot}.
 */
public interface SnapshotSearchProjection {
    /**
     * Gets id.
     *
     * @return the id
     */
    Integer getId();

    /**
     * Gets license plate value.
     *
     * @return the license plate value
     */
    String getLicensePlateValue();

    /**
     * Gets captured on.
     *
     * @return the captured on
     */
    LocalDateTime getCapturedOn();

    /**
     * Gets license plate conf.
     *
     * @return the license plate conf
     */
    Double getLicensePlateConf();

    /**
     * Gets vehicle image url.
     *
     * @return the vehicle image url
     */
    String getVehicleImageUrl();

    /**
     * Gets full frame image url.
     *
     * @return the full frame image url
     */
    String getFullFrameImageUrl();

    /**
     * Gets license plate image url.
     *
     * @return the license plate image url
     */
    String getLicensePlateImageUrl();

    /**
     * Gets camera name.
     *
     * @return the camera name
     */
    String getCameraName();

    /**
     * Gets reported.
     *
     * @return the reported
     */
    Boolean getReported();
}