package id.zappy.server.messaging.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Data;

/**
 * The type Frame object.
 */
@Data
public class FrameObjectDto {

    @JsonProperty("xyxy")
    private List<Integer> xyxy;

    @JsonProperty("detection_confidence")
    private Double detectionConfidence;

    @JsonProperty("face_id")
    private Integer faceId;

    @JsonProperty("face_uuid")
    private String faceUuid;

    @JsonProperty("predicted_gender")
    private Integer predictedGender;

    @JsonProperty("predicted_age")
    private Integer predictedAge;

    @JsonProperty("recognition_confidence")
    private Double recognitionConfidence;

}