package id.zappy.server.model.response.integration.zappyai;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * The type Token response.
 */
@Data
public class TokenResponse {
    @JsonProperty("access_token")
    private String accessToken;

    @JsonProperty("token_type")
    private String tokenType;
}
