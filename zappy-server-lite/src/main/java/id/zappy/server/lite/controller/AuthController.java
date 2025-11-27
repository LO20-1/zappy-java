package id.zappy.server.lite.controller;

import id.zappy.server.lite.model.request.LoginRequest;
import id.zappy.server.lite.model.request.RefreshTokenRequest;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.BearerTokenResponse;
import id.zappy.server.lite.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * The type Auth controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @SecurityRequirements
    @PostMapping("/login")
    @Operation(summary = "Login", description = "Authenticate user and return a Bearer token.")
    public ResponseEntity<BaseValueResponse<BearerTokenResponse>> login(
            @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @SecurityRequirements
    @PostMapping("/refresh-token")
    @Operation(summary = "Refresh Token", description = "Refresh the Bearer token using a valid refresh token.")
    public ResponseEntity<BaseValueResponse<BearerTokenResponse>> refreshToken(
            @RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(authService.refreshToken(request));
    }

}
