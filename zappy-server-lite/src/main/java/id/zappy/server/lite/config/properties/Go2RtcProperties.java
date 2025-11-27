package id.zappy.server.lite.config.properties;

import lombok.Getter;
import lombok.Setter;

/**
 * The type Go 2 rtc properties.
 */
@Getter
@Setter
public class Go2RtcProperties {

    private String endpoint;
    private String websocketEndpoint;
    private String username;
    private String password;

}
