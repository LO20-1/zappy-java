package id.zappy.server.lite.model.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * The type Report response.
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportResponse {

    private Integer id;
    private String cameraName;
    private String licensePlateValue;
    private String fullFrameImageUrl;
    private String vehicleImageUrl;
    private String licensePlateImageUrl;
    private String description;
    private String officer;
    private List<TagResponse> tags;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime capturedOn;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdOn;

}
