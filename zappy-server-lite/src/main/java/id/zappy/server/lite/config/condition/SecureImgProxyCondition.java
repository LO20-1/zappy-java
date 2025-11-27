package id.zappy.server.lite.config.condition;

import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.util.StringUtils;

/**
 * The type Secure img proxy condition.
 */
public class SecureImgProxyCondition implements Condition {
    @Override
    public boolean matches(ConditionContext context, @NotNull AnnotatedTypeMetadata metadata) {
        String key = context.getEnvironment()
                .getProperty("app.integration.image-proxy.key", String.class);
        String salt = context.getEnvironment()
                .getProperty("app.integration.image-proxy.salt", String.class);

        return StringUtils.hasText(key) && StringUtils.hasText(salt);
    }
}