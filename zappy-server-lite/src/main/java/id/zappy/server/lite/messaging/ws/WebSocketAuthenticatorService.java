package id.zappy.server.lite.messaging.ws;

import id.zappy.server.lite.config.properties.AuthProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Collections;

/**
 * The type Web socket authenticator service.
 */
@Component
public class WebSocketAuthenticatorService {

    private final AuthProperties authProperties;

    /**
     * Instantiates a new Web socket authenticator service.
     *
     * @param appProperties the app properties
     */
    public WebSocketAuthenticatorService(ZappyProperties appProperties) {
        this.authProperties = appProperties.getAuth();
    }

    /**
     * Gets authenticated or fail.
     *
     * @param username the username
     * @param password the password
     * @return the authenticated or fail
     * @throws AuthenticationException the authentication exception
     */
// This method MUST return a UsernamePasswordAuthenticationToken instance, the spring security chain is testing it with 'instanceof' later on. So don't use a subclass of it or any other class
    public UsernamePasswordAuthenticationToken getAuthenticatedOrFail(final String  username, final String password) throws AuthenticationException {
        if (username == null || username.trim().isEmpty()) {
            throw new AuthenticationCredentialsNotFoundException("Username was null or empty.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new AuthenticationCredentialsNotFoundException("Password was null or empty.");
        }

        // Add your own logic for retrieving user in fetchUserFromDb()
        if (username.equals(authProperties.getUsername()) && password.equals(authProperties.getPassword())) {
            return new UsernamePasswordAuthenticationToken(
                    username,
                    null,
                    Collections.singleton((GrantedAuthority) () -> "USER") // MUST provide at least one role
            );
        }

        throw new BadCredentialsException("Bad credentials for user " + username);
    }
}