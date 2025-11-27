package id.zappy.server.projection;

import id.zappy.server.entity.FrList;
import id.zappy.server.entity.Media;
import id.zappy.server.model.enums.Gender;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * The interface FR target face projection.
 */
public interface FrTargetFaceProjection {
    Integer getId();

    String getName();

    LocalDateTime getBirthdate();

    Gender getGender();

    String getDescription();

    LocalDateTime getCreatedOn();

    FrList getFrList();

    Set<Media> getMedias();
}