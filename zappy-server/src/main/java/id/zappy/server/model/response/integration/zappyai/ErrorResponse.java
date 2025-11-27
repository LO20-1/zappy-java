package id.zappy.server.model.response.integration.zappyai;

import id.zappy.server.model.response.BaseResponse;
import lombok.Data;

/**
 * The type Error response.
 */
@Data
public class ErrorResponse extends BaseResponse {

    private String detail;

}
