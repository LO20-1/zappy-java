package id.zappy.server.lite.service.integration.zappyai;

import id.zappy.server.lite.model.enums.InferenceStatus;
import lombok.Data;

/**
 * The type Inference state response.
 */
@Data
public class InferenceStateResponse {

    private InferenceStatus status;

}
