package id.zappy.server.config;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

@ExtendWith(MockitoExtension.class)
class AuditingConfigTest {

    @Mock
    private SecurityContext securityContext;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private AuditingConfig.SpringSecurityAuditAwareImpl auditAware;

    @BeforeEach
    void setUp() {
        SecurityContextHolder.setContext(securityContext);
    }

    @Test
    void whenAuthenticated_returnUsername() {
        // Arrange
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.isAuthenticated()).thenReturn(true);
        when(authentication.getPrincipal()).thenReturn("testUser");

        // Act
        Optional<String> auditor = auditAware.getCurrentAuditor();

        // Assert
        assertTrue(auditor.isPresent());
        assertEquals("testUser", auditor.get());
    }

    @Test
    void whenNotAuthenticated_returnAnonymous() {
        // Arrange
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.isAuthenticated()).thenReturn(false);

        // Act
        Optional<String> auditor = auditAware.getCurrentAuditor();

        // Assert
        assertTrue(auditor.isPresent());
        assertEquals("Anonymous", auditor.get());
    }

    @Test
    void whenAuthenticationIsNull_returnAnonymous() {
        // Arrange
        when(securityContext.getAuthentication()).thenReturn(null);

        // Act
        Optional<String> auditor = auditAware.getCurrentAuditor();

        // Assert
        assertTrue(auditor.isPresent());
        assertEquals("Anonymous", auditor.get());
    }

}