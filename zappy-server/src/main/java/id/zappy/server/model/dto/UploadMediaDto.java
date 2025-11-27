package id.zappy.server.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Upload Media Dto Class.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UploadMediaDto {
    private Integer mediaId;
    private String uploadUrl;
}
