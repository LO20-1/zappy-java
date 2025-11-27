package id.zappy.server.lite.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * The type Camera request.
 */
@Data
public class CameraRequest {

    @NotBlank
    private String name;
    private Integer maxFps;
    private Float objectDetectionThreshold;
    private Float licensePlateThreshold;
    private Float ocrThreshold;
    @NotBlank
    private String source;

}
