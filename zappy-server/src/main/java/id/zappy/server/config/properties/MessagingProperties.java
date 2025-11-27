package id.zappy.server.config.properties;

import lombok.Getter;
import lombok.Setter;

/**
 * Messaging configuration properties.
 */
@Getter
@Setter
public class MessagingProperties {

    private String aiTcpEndpoint;
    private String frMqTopic;
}
