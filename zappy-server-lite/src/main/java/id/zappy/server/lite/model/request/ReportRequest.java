package id.zappy.server.lite.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * The type Report request.
 */
@Data
@Builder
public class ReportRequest {

    @NotNull
    private Integer snapshotId;
    @NotBlank
    private String description;
    @NotBlank
    private String officer;
    @NotEmpty
    private List<Integer> tagIds;

}
