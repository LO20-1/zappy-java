package id.zappy.server.config;

import id.zappy.server.config.properties.MessagingProperties;
import id.zappy.server.config.properties.ZappyProperties;
import id.zappy.server.messaging.FrMessageHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.zeromq.dsl.ZeroMq;
import org.springframework.messaging.MessageChannel;
import org.zeromq.SocketType;
import org.zeromq.ZContext;

/**
 * Configuration for ZeroMQ.
 *
 */
@Configuration
public class ZeroMqConfig {

    private final MessagingProperties messagingProps;

    public ZeroMqConfig(ZappyProperties properties) {
        this.messagingProps = properties.getMessaging();
    }

    @Bean
    ZContext context() {
        return new ZContext();
    }

    @Bean
    public MessageChannel inputChannel() {
        return new DirectChannel();
    }

    /**
     * ZeroMQ subscriber flow bean.
     *
     * @param context ZeroMQ context.
     * @return ZeroMQ subscriber flow.
     */
    @Bean
    public IntegrationFlow zeroMqSubscriberFlow(
        ZContext context, FrMessageHandler handler) {
        return IntegrationFlow.from(
                ZeroMq.inboundChannelAdapter(context, SocketType.SUB)
                    .connectUrl(messagingProps.getAiTcpEndpoint())
                    .topics(messagingProps.getFrMqTopic()))
            .channel(inputChannel())
            .handle(handler)
            .get();
    }
}
