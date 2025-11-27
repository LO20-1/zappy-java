package id.zappy.server.model.response.integration.zappyai;


import com.fasterxml.jackson.annotation.JsonProperty;
import id.zappy.server.model.response.BaseResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * The type Ai base response.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class AiBaseResponse extends BaseResponse {

    @JsonProperty("message")
    private String message;

}
