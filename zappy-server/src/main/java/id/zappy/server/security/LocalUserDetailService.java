package id.zappy.server.security;

import id.zappy.server.config.properties.AuthProperties;
import id.zappy.server.config.properties.ZappyProperties;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * UserDetailsService implementation with Local User.
 */
@Service
public class LocalUserDetailService implements UserDetailsService {

    private final AuthProperties authProperties;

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
