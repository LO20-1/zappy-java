package id.zappy.server.lite.service.integration.zappyai;

import lombok.Data;

/**
 * The type Init inference request.
 */
@Data
public class InitInferenceRequest {

    private String name;
    private String source;
    private Integer maxFps;
    private Float objectDetectionThreshold;
    private Float licensePlateDetectionThreshold;
    private Float ocrThreshold;

}
