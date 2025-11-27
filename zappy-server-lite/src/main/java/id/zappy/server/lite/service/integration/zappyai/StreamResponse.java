package id.zappy.server.lite.service.integration.zappyai;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * The type Stream response.
 */
@Data
public class StreamResponse {
    @JsonProperty("name")
    private String name;

    @JsonProperty("source")
    private String source;

    @JsonProperty("max_fps")
    private int maxFps;

    @JsonProperty("object_detection_threshold")
    private double objectDetectionThreshold;

    @JsonProperty("license_plate_detection_threshold")
    private double licensePlateDetectionThreshold;

    @JsonProperty("ocr_threshold")
    private double ocrThreshold;
}
