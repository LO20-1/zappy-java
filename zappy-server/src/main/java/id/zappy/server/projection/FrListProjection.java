package id.zappy.server.projection;

import id.zappy.server.entity.FrTargetFace;
import java.time.LocalDateTime;
import java.util.List;

/**
 * The interface FR List projection.
 */
public interface FrListProjection {

    Integer getId();

    String getName();

    String getColor();

    List<FrTargetFace> getFrTargetFaces();

    LocalDateTime getCreatedOn();
}