package id.zappy.server.model.dto;

import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

/**
 * DTO for camera parameters, including the camera's name,
 * polygons, and lines for monitoring areas.
 *
 * <p>Fields:</p>
 * <ul>
 *   <li><strong>polygon:</strong> A list of polygonal areas for object detection.</li>
 *   <li><strong>line:</strong> A list of lines used for object detection.</li>
 * </ul>
 */
@Data
public class CameraParamsDto {
    @Valid
    private List<CameraCoordinatePolygonDto> polygon = new ArrayList<>();
    @Valid
    private List<CameraCoordinateLineDto> line = new ArrayList<>();
}
