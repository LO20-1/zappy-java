package id.zappy.server.lite.config.properties;

import lombok.Getter;
import lombok.Setter;

/**
 * The type Image proxy properties.
 */
@Setter
@Getter
public class ImageProxyProperties {
    private String url;
    private String key;
    private String salt;
}
