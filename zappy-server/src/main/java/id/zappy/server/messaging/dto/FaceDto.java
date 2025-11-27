package id.zappy.server.messaging.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Data;

/**
 * The type Face.
 */
@Data
public class FaceDto {

    @JsonProperty("tracker_id")
    private String trackerId;

    @JsonProperty("xyxy")
    private List<Integer> xyxy;

    @JsonProperty("detection_confidence")
    private double detectionConfidence;

    @JsonProperty("face_id")
    private int faceId;

    @JsonProperty("face_uuid")
    private String faceUuid;

    @JsonProperty("predicted_gender")
    private int predictedGender;

    @JsonProperty("predicted_age")
    private int predictedAge;

    @JsonProperty("recognition_confidence")
    private double recognitionConfidence;

    @JsonProperty("object_path")
    private String objectPath;

}