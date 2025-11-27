package id.zappy.server.lite.model.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import id.zappy.server.lite.model.enums.ConfirmationStatus;
import java.time.LocalDateTime;
import lombok.Data;


/**
 * The type Snapshot response.
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SnapshotResponse {

    private Integer id;
    private String licensePlateValue;
    private Long licensePlateConf;
    private String licensePlateImageUrl;
    private String vehicleImageUrl;
    private String fullFrameImageUrl;
    private ConfirmationStatus confirmationStatus;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime capturedOn;
    private String cameraName;
    private Boolean reported;

}
