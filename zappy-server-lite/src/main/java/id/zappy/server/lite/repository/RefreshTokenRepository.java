package id.zappy.server.lite.repository;

import id.zappy.server.lite.entity.RefreshToken;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


/**
 * The interface Refresh token repository.
 */
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Integer> {

    /**
     * Find by token and expired on more than optional.
     *
     * @param token     the token
     * @param expiredOn the expired on
     * @return the optional
     */
    @Query("select r from RefreshToken r where r.deleted = false and r.token = :token and r.expiredOn > :expiredOn")
    Optional<RefreshToken> findByTokenAndExpiredOnMoreThan(String token, LocalDateTime expiredOn);

}