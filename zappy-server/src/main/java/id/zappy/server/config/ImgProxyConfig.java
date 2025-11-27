package id.zappy.server.config;

import id.zappy.common.service.imageproxy.ImageProxyService;
import id.zappy.common.service.imageproxy.SignedImageProxyService;
import id.zappy.common.service.imageproxy.UnsignedImageProxyService;
import id.zappy.server.config.condition.SecureImgProxyCondition;
import id.zappy.server.config.properties.ImageProxyProperties;
import id.zappy.server.config.properties.IntegrationProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;

/**
 * The type Img proxy config.
 */
@Configuration
public class ImgProxyConfig {

    private final ImageProxyProperties imgProxyProps;

    public ImgProxyConfig(IntegrationProperties integrationProperties) {
        this.imgProxyProps = integrationProperties.getImageProxy();
    }

    @Bean
    @Conditional(SecureImgProxyCondition.class)
    ImageProxyService signedImageProxyService() {
        return new SignedImageProxyService.Builder()
            .withProxyUrl(imgProxyProps.getUrl())
            .withSalt(imgProxyProps.getSalt())
            .withKey(imgProxyProps.getKey())
            .build();
    }

    @Bean
    @ConditionalOnMissingBean
    ImageProxyService unsignedImageProxyService() {
        return new UnsignedImageProxyService(imgProxyProps.getUrl());
    }
}
