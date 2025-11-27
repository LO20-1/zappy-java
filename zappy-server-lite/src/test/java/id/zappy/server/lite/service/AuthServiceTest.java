package id.zappy.server.lite.service;

import id.zappy.server.lite.config.properties.AuthProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.entity.RefreshToken;
import id.zappy.server.lite.exception.ApplicationErrorCode;
import id.zappy.server.lite.exception.ServiceException;
import id.zappy.server.lite.model.request.LoginRequest;
import id.zappy.server.lite.model.request.RefreshTokenRequest;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.BearerTokenResponse;
import id.zappy.server.lite.repository.RefreshTokenRepository;
import id.zappy.server.lite.security.JwtTokenFactory;
import id.zappy.server.lite.security.SecurityUser;
import id.zappy.server.lite.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private RefreshTokenRepository refreshTokenRepository;

    @Mock
    private ZappyProperties zappyProperties;

    @Mock
    private JwtTokenFactory jwtTokenFactory;

    @InjectMocks
    private AuthServiceImpl authService;


    @Test
    void login_Successful() {
        // Arrange
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUsername("testUser");
        loginRequest.setPassword("testPassword");

        Authentication authentication = mock(Authentication.class);
        SecurityUser securityUser = new SecurityUser("testUser", "testPassword");

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(securityUser);
        when(jwtTokenFactory.generateToken(anyString(), anyList())).thenReturn("accessToken");

        RefreshToken mocked = new RefreshToken();
        mocked.setToken("refreshToken");
        mocked.setExpiredOn(LocalDateTime.now());
        when(jwtTokenFactory.generateRefreshToken(anyString()))
                .thenReturn(mocked);
        when(refreshTokenRepository.save(any()))
                .thenReturn(mocked);

        // Act
        BaseValueResponse<BearerTokenResponse> response = authService.login(loginRequest);

        // Assert
        assertNotNull(response);
        assertEquals("Bearer", response.getValue().getType());
        assertEquals("accessToken", response.getValue().getAccessToken());
        assertEquals("refreshToken", response.getValue().getRefreshToken());
    }

    @Test
    void login_BadCredentials() {
        // Arrange
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUsername("testUser");
        loginRequest.setPassword("wrongPassword");

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new BadCredentialsException("Bad credentials"));

        // Act & Assert
        ServiceException exception = assertThrows(ServiceException.class, () -> authService.login(loginRequest));
        assertEquals(ApplicationErrorCode.BAD_REQUEST, exception.getErrorCode());
    }

    @Test
    void refreshToken_Successful() {
        // Arrange
        RefreshTokenRequest refreshTokenRequest = new RefreshTokenRequest();
        refreshTokenRequest.setRefreshToken("validRefreshToken");

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setToken("validRefreshToken");
        refreshToken.setUsername("testUser");
        refreshToken.setExpiredOn(LocalDateTime.now().plusDays(1));

        AuthProperties authProperties = new AuthProperties();
        authProperties.setUsername("testUser");

        when(refreshTokenRepository.findByTokenAndExpiredOnMoreThan(anyString(), any(LocalDateTime.class)))
                .thenReturn(Optional.of(refreshToken));
        when(zappyProperties.getAuth()).thenReturn(authProperties);
        when(jwtTokenFactory.generateToken(anyString(), anyList())).thenReturn("newAccessToken");

        RefreshToken mocked = new RefreshToken();
        mocked.setToken("newRefreshToken");
        mocked.setExpiredOn(LocalDateTime.now());
        when(jwtTokenFactory.generateRefreshToken(anyString()))
                .thenReturn(mocked);
        when(refreshTokenRepository.save(any()))
                .thenReturn(mocked);

        // Act
        BaseValueResponse<BearerTokenResponse> response = authService.refreshToken(refreshTokenRequest);

        // Assert
        assertNotNull(response);
        assertEquals("Bearer", response.getValue().getType());
        assertEquals("newAccessToken", response.getValue().getAccessToken());
        assertEquals("newRefreshToken", response.getValue().getRefreshToken());
    }

    @Test
    void refreshToken_InvalidToken() {
        // Arrange
        RefreshTokenRequest refreshTokenRequest = new RefreshTokenRequest();
        refreshTokenRequest.setRefreshToken("invalidToken");

        when(refreshTokenRepository.findByTokenAndExpiredOnMoreThan(anyString(), any(LocalDateTime.class)))
                .thenReturn(Optional.empty());

        // Act & Assert
        ServiceException exception = assertThrows(ServiceException.class, () -> authService.refreshToken(refreshTokenRequest));
        assertEquals(ApplicationErrorCode.ITEM_NOT_FOUND, exception.getErrorCode());
    }

    @Test
    void refreshToken_ForbiddenUser() {
        // Arrange
        RefreshTokenRequest refreshTokenRequest = new RefreshTokenRequest();
        refreshTokenRequest.setRefreshToken("validRefreshToken");

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setToken("validRefreshToken");
        refreshToken.setUsername("differentUser");
        refreshToken.setExpiredOn(LocalDateTime.now().plusDays(1));

        AuthProperties authProperties = new AuthProperties();
        authProperties.setUsername("testUser");

        when(refreshTokenRepository.findByTokenAndExpiredOnMoreThan(anyString(), any(LocalDateTime.class)))
                .thenReturn(Optional.of(refreshToken));
        when(zappyProperties.getAuth()).thenReturn(authProperties);

        // Act & Assert
        ServiceException exception = assertThrows(ServiceException.class, () -> authService.refreshToken(refreshTokenRequest));
        assertEquals(ApplicationErrorCode.FORBIDDEN, exception.getErrorCode());
    }
}