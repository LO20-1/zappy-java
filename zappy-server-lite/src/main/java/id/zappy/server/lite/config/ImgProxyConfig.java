package id.zappy.server.lite.config;

import id.zappy.common.service.imageproxy.ImageProxyService;
import id.zappy.common.service.imageproxy.SignedImageProxyService;
import id.zappy.common.service.imageproxy.UnsignedImageProxyService;
import id.zappy.server.lite.config.condition.SecureImgProxyCondition;
import id.zappy.server.lite.config.properties.ImageProxyProperties;
import id.zappy.server.lite.config.properties.IntegrationProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;

/**
 * The type Img proxy config.
 */
@Configuration
@RequiredArgsConstructor
public class ImgProxyConfig {

    private final IntegrationProperties integrationProperties;

    @Bean
    @Conditional(SecureImgProxyCondition.class)
    ImageProxyService signedImageProxyService() {
        ImageProxyProperties imgProxyProps = integrationProperties.getImageProxy();
        return new SignedImageProxyService.Builder()
            .withProxyUrl(imgProxyProps.getUrl())
            .withSalt(imgProxyProps.getSalt())
            .withKey(imgProxyProps.getKey())
            .build();
    }

    @Bean
    @ConditionalOnMissingBean
    ImageProxyService unsignedImageProxyService() {
        ImageProxyProperties imgProxyProps = integrationProperties.getImageProxy();
        return new UnsignedImageProxyService(imgProxyProps.getUrl());
    }
}
