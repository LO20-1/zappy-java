package id.zappy.server.messaging.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Data;


/**
 * The type Face recognition data.
 */
@Data
public class FaceRecognitionMessageDto {

    @JsonProperty("objects")
    private FaceObjectsDto objects;

    @JsonProperty("stream_name")
    private String streamName;

    @JsonProperty("frame_path")
    private String framePath;

    @JsonProperty("frame_objects")
    private List<FrameObjectDto> frameObjects;

}
