package id.zappy.server.lite.service.integration;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;


/**
 * The type Basic credentials.
 */
public class BasicCredentials {

    private final String username;
    private final String password;

    /**
     * Instantiates a new Basic credentials.
     *
     * @param username the username
     * @param password the password
     */
    public BasicCredentials(@NotNull String username, @NotNull String password) {
        this.username = Objects.requireNonNull(username, "username must not be null");
        this.password = Objects.requireNonNull(password, "password must not be null");
    }

    /**
     * Generate signature string.
     *
     * @return the string
     */
    public String generateSignature() {
        return okhttp3.Credentials.basic(this.username, this.password);
    }
}
