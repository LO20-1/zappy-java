package id.zappy.server.config.properties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JwtProperties {

    private String secret;
    private Long accessTokenExpiryMillis;
    private Long refreshTokenExpiryMillis;

}
