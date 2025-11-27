package id.zappy.server.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Class for camera dto.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class CameraDto {
    private Integer id;
    private String name;
    private String cameraTags;
    private String rtspUrl;
    private String aiEngines;
    private Boolean enabled;
    private LocalDateTime createdOn;
    private CameraParamsDto frParam;
    private CameraParamsDto ocParam;
    private CameraParamsDto lprParam;
}
