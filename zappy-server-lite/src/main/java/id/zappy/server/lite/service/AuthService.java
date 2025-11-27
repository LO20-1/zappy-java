package id.zappy.server.lite.service;

import id.zappy.server.lite.model.request.LoginRequest;
import id.zappy.server.lite.model.request.RefreshTokenRequest;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.BearerTokenResponse;

/**
 * The interface Auth service.
 */
public interface AuthService {

    /**
     * Login base value response.
     *
     * @param request the request
     * @return the base value response
     */
    BaseValueResponse<BearerTokenResponse> login(LoginRequest request);

    /**
     * Refresh token base value response.
     *
     * @param request the request
     * @return the base value response
     */
    BaseValueResponse<BearerTokenResponse> refreshToken(RefreshTokenRequest request);

}
