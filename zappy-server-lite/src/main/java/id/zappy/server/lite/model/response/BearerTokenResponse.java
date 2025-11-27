package id.zappy.server.lite.model.response;

import lombok.Builder;
import lombok.Data;

/**
 * The type Bearer token response.
 */
@Data
@Builder
public class BearerTokenResponse {

    private String type;
    private String accessToken;
    private String refreshToken;

}
