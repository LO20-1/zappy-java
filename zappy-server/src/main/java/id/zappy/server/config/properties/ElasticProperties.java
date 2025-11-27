package id.zappy.server.config.properties;

import lombok.Getter;
import lombok.Setter;

/**
 * Elastic Configuration properties.
 */
@Getter
@Setter
public class ElasticProperties {

    private String schema;
    private String host;
    private Integer port;
    private String username;
    private String password;

}
