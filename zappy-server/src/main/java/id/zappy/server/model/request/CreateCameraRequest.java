package id.zappy.server.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for create a new camera.
 */
@Data
public class CreateCameraRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String cameraTags;

    @NotBlank
    private String rtspUrl;

    @NotBlank
    private String aiEngines;

    private Boolean enabled;
}