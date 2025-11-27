package id.zappy.server.lite.security;

import id.zappy.server.lite.config.properties.AuthProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * The type Local user detail service.
 */
@Service
public class LocalUserDetailService implements UserDetailsService {

    private final AuthProperties authProperties;

    /**
     * Instantiates a new Local user detail service.
     *
     * @param properties the properties
     */
    public LocalUserDetailService(ZappyProperties properties) {
        this.authProperties = properties.getAuth();
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (username.equals(authProperties.getUsername())) {
            return new SecurityUser(authProperties.getUsername(), authProperties.getPassword());
        }

        throw new UsernameNotFoundException("User not found");
    }
}
