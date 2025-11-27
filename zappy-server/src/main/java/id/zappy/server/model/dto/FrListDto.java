package id.zappy.server.model.dto;

import id.zappy.server.entity.FrList;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link FrList}.
 */
public record FrListDto(
    Integer id,
    @NotNull @Size(max = 50) String name,
    @NotNull @Size(max = 7) String color,
    Integer faceCount,
    LocalDateTime createdOn)
    implements Serializable {
}