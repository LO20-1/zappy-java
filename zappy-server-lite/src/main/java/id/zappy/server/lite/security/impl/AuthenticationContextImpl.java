package id.zappy.server.lite.security.impl;

import id.zappy.server.lite.security.AuthenticationContext;
import id.zappy.server.lite.security.SecurityUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 * The type Authentication context.
 */
@Component
@RequiredArgsConstructor
public class AuthenticationContextImpl implements AuthenticationContext {

    @Override
    public Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    @Override
    public String getCurrentLoggedInUsername() {
        Authentication authentication = this.getAuthentication();

        if (authentication.isAuthenticated()) {
            SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();
            return securityUser.getUsername();
        }

        return null;
    }
}
