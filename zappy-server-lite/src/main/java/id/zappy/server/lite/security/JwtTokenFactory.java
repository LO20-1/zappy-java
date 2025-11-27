package id.zappy.server.lite.security;

import id.zappy.server.lite.config.properties.JwtProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.entity.RefreshToken;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.crypto.SecretKey;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.function.Function;


/**
 * The type Jwt token factory.
 */
@Component
@Slf4j
public class JwtTokenFactory {

    private static final SecureRandom random = new SecureRandom();
    private final JwtProperties jwt;

    /**
     * Instantiates a new Jwt token factory.
     *
     * @param zappyProperties the zappy properties
     */
    public JwtTokenFactory(ZappyProperties zappyProperties) {
        jwt = zappyProperties.getJwt();
    }

    /**
     * Extract username string.
     *
     * @param token the token
     * @return the string
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Extract all claims claims.
     *
     * @param token the token
     * @return the claims
     */
    public Claims extractAllClaims(String token) {
        return (Claims) Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parse(token).getPayload();
    }

    /**
     * Extract claim t.
     *
     * @param <T>            the type parameter
     * @param token          the token
     * @param claimsResolver the claims resolver
     * @return the t
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Extract expiration date.
     *
     * @param token the token
     * @return the date
     */
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    /**
     * Validate token boolean.
     *
     * @param token       the token
     * @param userDetails the user details
     * @return the boolean
     */
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String email = extractUsername(token);
        return (email.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    /**
     * Is token expired boolean.
     *
     * @param token the token
     * @return the boolean
     */
    public Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    /**
     * Generate token string.
     *
     * @param email the email
     * @param roles the roles
     * @return the string
     */
    public String generateToken(String email, List<String> roles) {
        return Jwts.builder()
                .subject(email).claim("role", roles)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(Date.from(Instant.now().plus(jwt.getAccessTokenExpiryMillis(), ChronoUnit.MILLIS)))
                .signWith(getSigningKey()).compact();
    }

    /**
     * Generate refresh token refresh token.
     *
     * @param email the email
     * @return the refresh token
     */
    public RefreshToken generateRefreshToken(String email){
        BigInteger randomBigInteger = new BigInteger(256, random);
        String randomString = randomBigInteger.toString(32);
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUsername(email);
        refreshToken.setToken(randomString);
        refreshToken.setExpiredOn(LocalDateTime.now()
                .plus(jwt.getRefreshTokenExpiryMillis(), ChronoUnit.MILLIS));
        return refreshToken;
    }

    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwt.getSecret());
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Validate token boolean.
     *
     * @param token the token
     * @return the boolean
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parse(token);
            return true;
        } catch (MalformedJwtException e) {
            log.info("Invalid JWT token.");
            log.trace("Invalid JWT token: {}", e.getMessage());
        } catch (ExpiredJwtException e) {
            log.info("Expired JWT token.");
            log.trace("Expired JWT token: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
            log.info("Unsupported JWT token.");
            log.trace("Unsupported JWT token: {}", e.getMessage());
        } catch (IllegalArgumentException e) {
            log.info("JWT token compact of handler are invalid.");
            log.trace("JWT token compact of handler are invalid: {}", e.getMessage());
        }
        return false;
    }

    /**
     * Gets token.
     *
     * @param httpServletRequest the http servlet request
     * @return the token
     */
    public String getToken(HttpServletRequest httpServletRequest) {
        final String bearerToken = httpServletRequest.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        } // The part after "Bearer "
        return null;
    }

}
