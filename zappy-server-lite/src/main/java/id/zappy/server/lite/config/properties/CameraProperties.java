package id.zappy.server.lite.config.properties;

import lombok.Getter;
import lombok.Setter;

/**
 * The type Camera properties.
 */
@Getter
@Setter
public class CameraProperties {

    private Integer maxCount;
    private Integer maxFps;
    private Float objectDetectionThreshold;
    private Float licensePlateThreshold;
    private Float ocrThreshold;

}
