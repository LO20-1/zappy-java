package id.zappy.server.repository;

import id.zappy.server.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Integer> {

    @Query("select r from RefreshToken r where r.deleted = false and r.token = :token and r.expiredOn > :expiredOn")
    Optional<RefreshToken> findByTokenAndExpiredOnMoreThan(String token, LocalDateTime expiredOn);

}