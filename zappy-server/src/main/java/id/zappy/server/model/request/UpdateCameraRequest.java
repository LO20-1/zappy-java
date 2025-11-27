package id.zappy.server.model.request;

import id.zappy.server.model.dto.CameraParamsDto;
import jakarta.validation.Valid;
import lombok.Data;

/**
 * Request class for update camera.
 */
@Data
public class UpdateCameraRequest {

    private String name;
    private String cameraTags;
    private String rtspUrl;
    private String aiEngines;
    private Boolean enabled;
    @Valid
    private CameraParamsDto ocParam;
    @Valid
    private CameraParamsDto lprParam;
    @Valid
    private CameraParamsDto frParam;

}