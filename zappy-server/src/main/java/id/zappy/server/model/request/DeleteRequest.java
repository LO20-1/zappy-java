package id.zappy.server.model.request;

import jakarta.validation.constraints.NotBlank;
import java.util.List;
import lombok.Data;

/**
 * Request class for delete batch.
 */
@Data
public class DeleteRequest {

    @NotBlank
    private List<Integer> list;

}