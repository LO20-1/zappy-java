package id.zappy.server.model.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BearerTokenResponse {

    private String type;
    private String accessToken;
    private String refreshToken;

}
