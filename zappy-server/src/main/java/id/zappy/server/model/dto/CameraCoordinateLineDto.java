package id.zappy.server.model.dto;

import id.zappy.server.validation.ValidPointRange;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO class representing a camera coordinate item,
 * which includes the name, associated object classes, and coordinates.
 *
 * <p>Example:</p>
 * <ul>
 *   <li><strong>name:</strong> "line"</li>
 *   <li><strong>color:</strong> "#ED6237"</li>
 *   <li><strong>classes:</strong> ['person', 'car', 'truck']</li>
 *   <li><strong>coordinates:</strong> [[[0.5, 0.1], [0.5, 0.9]], [[0.4, 0.1], [0.4, 0.9]]]</li>
 * </ul>
 *
 * <p>The <strong>coordinates</strong> field represents a list of points in a 2D space,
 * where each point is defined by two values (X and Y). For example,
 * the above coordinate list defines a rectangle on the plane.</p>
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CameraCoordinateLineDto {

    @NotBlank
    private String name;
    @NotBlank
    private String color;
    @NotEmpty
    private List<String> classes = new ArrayList<>();
    @NotEmpty
    @ValidPointRange
    private List<List<List<Double>>> coordinates = new ArrayList<>();

}
