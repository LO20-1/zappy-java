package id.zappy.server.lite.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

/**
 * The type Tag response.
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TagResponse {

    private Integer id;
    private String label;
    private String iconCode;

}
