package id.zappy.server.lite.security;

import org.springframework.security.core.Authentication;

/**
 * The interface Authentication context.
 */
public interface AuthenticationContext {

    /**
     * Gets authentication.
     *
     * @return the authentication
     */
    Authentication getAuthentication();

    /**
     * Gets current logged in username.
     *
     * @return the current logged-in username
     */
    String getCurrentLoggedInUsername();

}
