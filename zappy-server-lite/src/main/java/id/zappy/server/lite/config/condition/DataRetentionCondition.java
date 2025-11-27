package id.zappy.server.lite.config.condition;

import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

/**
 * The type Data retention condition.
 */
public class DataRetentionCondition implements Condition {
    
    @Override
    public boolean matches(ConditionContext context, @NotNull AnnotatedTypeMetadata metadata) {
        return Boolean.TRUE.equals(context.getEnvironment()
                .getProperty("app.data-retention.enabled", boolean.class));
    }
    
}
