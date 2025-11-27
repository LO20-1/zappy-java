package id.zappy.server.service;

import id.zappy.server.model.request.LoginRequest;
import id.zappy.server.model.request.RefreshTokenRequest;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.model.response.BearerTokenResponse;

/**
 * AuthService interface.
 */
public interface AuthService {

    BaseValueResponse<BearerTokenResponse> login(LoginRequest request);

    BaseValueResponse<BearerTokenResponse> refreshToken(RefreshTokenRequest request);

}
