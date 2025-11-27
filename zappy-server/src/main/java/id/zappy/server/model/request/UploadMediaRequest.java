package id.zappy.server.model.request;

import id.zappy.server.model.enums.ObjectFolder;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Upload Media Request Class.
 */
@Data
public class UploadMediaRequest {

    @NotBlank
    private String fileName;
    private ObjectFolder objectFolder = ObjectFolder.ASSETS;

}
