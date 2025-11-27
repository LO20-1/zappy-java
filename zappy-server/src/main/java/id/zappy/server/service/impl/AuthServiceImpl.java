package id.zappy.server.service.impl;

import java.time.LocalDateTime;
import java.util.Collections;
import id.zappy.server.config.properties.AuthProperties;
import id.zappy.server.config.properties.ZappyProperties;
import id.zappy.server.entity.RefreshToken;
import id.zappy.server.exception.ApplicationErrorCode;
import id.zappy.server.exception.ServiceException;
import id.zappy.server.model.request.LoginRequest;
import id.zappy.server.model.request.RefreshTokenRequest;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.model.response.BearerTokenResponse;
import id.zappy.server.repository.RefreshTokenRepository;
import id.zappy.server.security.JwtTokenFactory;
import id.zappy.server.security.SecurityUser;
import id.zappy.server.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

/**
 * AuthService implementation.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final RefreshTokenRepository refreshTokenRepository;
    private final ZappyProperties zappyProperties;
    private final JwtTokenFactory jwtTokenFactory;

    @Override
    public BaseValueResponse<BearerTokenResponse> login(LoginRequest request) {
        Authentication authentication = authenticateUser(request.getUsername(), request.getPassword());

        SecurityUser user = (SecurityUser) authentication.getPrincipal();
        return BaseValueResponse.<BearerTokenResponse>builder()
                .value(this.generateTokenResponse(user.getUsername()))
                .build();
    }

    @Override
    public BaseValueResponse<BearerTokenResponse> refreshToken(RefreshTokenRequest request) {
        RefreshToken refreshToken = validateRefreshToken(request.getRefreshToken());

        AuthProperties authProperties = zappyProperties.getAuth();
        validateUser(refreshToken, authProperties.getUsername());

        refreshToken.setDeleted(true);
        refreshTokenRepository.save(refreshToken);

        return BaseValueResponse.<BearerTokenResponse>builder()
                .value(this.generateTokenResponse(authProperties.getUsername()))
                .build();
    }

    private Authentication authenticateUser(String username, String password) {
        try {
            return authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password));
        } catch (DisabledException | BadCredentialsException | LockedException e) {
            log.error("Error when authenticating user", e);
            throw new ServiceException("Error when authenticating user", ApplicationErrorCode.BAD_REQUEST);
        }
    }

    private RefreshToken validateRefreshToken(String token) {
        return refreshTokenRepository.findByTokenAndExpiredOnMoreThan(token, LocalDateTime.now())
                .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
    }

    private void validateUser(RefreshToken refreshToken, String expectedUsername) {
        if (!refreshToken.getUsername().equals(expectedUsername)) {
            throw new ServiceException(ApplicationErrorCode.FORBIDDEN);
        }
    }

    private BearerTokenResponse generateTokenResponse(String username) {
        String accessToken = jwtTokenFactory.generateToken(username, Collections.emptyList());
        RefreshToken refreshToken = jwtTokenFactory.generateRefreshToken(username);
        refreshToken = refreshTokenRepository.save(refreshToken);

        return BearerTokenResponse.builder()
                .type("Bearer")
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .build();
    }
}
