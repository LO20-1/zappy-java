package id.zappy.server.security;

import org.springframework.security.core.Authentication;

/**
 * AuthenticationContext interface.
 */
public interface AuthenticationContext {

    Authentication getAuthentication();

    String getCurrentLoggedInUsername();

}
