package id.zappy.server.model.dto;

import id.zappy.server.entity.Media;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for {@link Media}.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public final class MediaDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 0L;
    private Integer id;
    private @NotNull @Size(max = 100) String path;
    private @NotNull String mediaUrl;
    private @NotNull @Size(max = 50) String mimeType;
    private @NotNull @Size(max = 50) String fileName;
    private @NotNull Integer fileSize;

}