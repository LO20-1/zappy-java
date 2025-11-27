package id.zappy.server.lite.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * The type Refresh token request.
 */
@Data
public class RefreshTokenRequest {

    @NotBlank
    private String refreshToken;

}
