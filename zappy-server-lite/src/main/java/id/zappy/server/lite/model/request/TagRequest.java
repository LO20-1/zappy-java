package id.zappy.server.lite.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

/**
 * The type Tag request.
 */
@Data
@Builder
public class TagRequest {

    @NotBlank
    private String label;
    @NotBlank
    private String iconCode;

}
