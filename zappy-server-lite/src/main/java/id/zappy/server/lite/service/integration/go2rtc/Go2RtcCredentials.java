package id.zappy.server.lite.service.integration.go2rtc;

import id.zappy.server.lite.service.integration.BasicCredentials;
import org.jetbrains.annotations.NotNull;

/**
 * The type Go 2 rtc credentials.
 */
public class Go2RtcCredentials extends BasicCredentials {

    /**
     * Instantiates a new Go 2 rtc credentials.
     *
     * @param username the username
     * @param password the password
     */
    public Go2RtcCredentials(@NotNull String username, @NotNull String password) {
        super(username, password);
    }
}
