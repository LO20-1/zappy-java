package id.zappy.server.lite.exception;

import id.zappy.server.lite.model.response.BaseResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * The Base error response.
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class BaseErrorResponse extends BaseResponse {

    private ErrorMessage error;

}
