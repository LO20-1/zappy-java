package id.zappy.server.model.request.integration.zappyai;

import lombok.Data;

/**
 * The type Init inference request.
 */
@Data
public class InitInferenceRequest {

    private String name;
    private String source;

}