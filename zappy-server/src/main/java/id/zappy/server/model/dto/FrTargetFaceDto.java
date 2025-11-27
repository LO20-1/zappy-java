package id.zappy.server.model.dto;

import id.zappy.server.entity.FrTargetFace;
import id.zappy.server.model.enums.Gender;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for {@link FrTargetFace}.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public final class FrTargetFaceDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 0L;
    private Integer id;
    private @NotNull @Size(max = 50) String name;
    private @NotNull LocalDateTime birthdate;
    private @NotNull Gender gender;
    private @NotNull @Size(max = 50) String description;
    private LocalDateTime createdOn;
    private FrListDto frList;
    private Set<MediaDto> medias;

}