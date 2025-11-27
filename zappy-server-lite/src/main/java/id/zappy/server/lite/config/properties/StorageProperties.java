package id.zappy.server.lite.config.properties;

import lombok.Getter;
import lombok.Setter;

/**
 * The type Storage properties.
 */
@Getter
@Setter
public class StorageProperties {

    private String endpoint;
    private String accessKey;
    private String secretKey;
    private String bucketName;
    private Integer expiryInSeconds;

}
