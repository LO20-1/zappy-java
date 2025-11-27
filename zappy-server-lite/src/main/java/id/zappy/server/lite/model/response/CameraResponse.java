package id.zappy.server.lite.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import id.zappy.server.lite.model.enums.CameraStatus;
import id.zappy.server.lite.model.enums.InferenceStatus;
import lombok.Builder;
import lombok.Data;

/**
 * The type Camera response.
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CameraResponse {

    private Integer id;
    private String name;
    private InferenceStatus status;
    private CameraStatus cameraStatus;
    private Integer maxFps;
    private Float objectDetectionThreshold;
    private Float licensePlateThreshold;
    private Float ocrThreshold;
    private String source;
    private String output;
    private String topic;

}
