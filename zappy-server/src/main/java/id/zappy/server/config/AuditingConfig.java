package id.zappy.server.config;

import java.util.Objects;
import java.util.Optional;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.lang.NonNull;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


/**
 * The type Auditing config.
 */
@Configuration
@EnableJpaAuditing
public class AuditingConfig {

    /**
     * Auditor provider auditor aware.
     *
     * @return the auditor aware
     */
    @Bean
    public AuditorAware<String> auditorProvider() {
        return new SpringSecurityAuditAwareImpl();
    }

    /**
     * The type Spring security audit aware.
     */
    static class SpringSecurityAuditAwareImpl implements AuditorAware<String> {

        @Override
        @NonNull
        public Optional<String> getCurrentAuditor() {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (Objects.nonNull(authentication) && authentication.isAuthenticated()) {
                String username = String.valueOf(authentication.getPrincipal());
                return Optional.ofNullable(username);
            }
            return Optional.of("Anonymous");
        }
    }

}
