package id.zappy.server.messaging.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Data;

/**
 * The type Face objects.
 */
@Data
public class FaceObjectsDto {

    @JsonProperty("faces")
    private List<FaceDto> faces;

}