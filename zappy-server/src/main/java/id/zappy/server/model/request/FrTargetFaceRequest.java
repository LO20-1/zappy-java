package id.zappy.server.model.request;

import id.zappy.server.model.enums.Gender;
import java.time.LocalDateTime;
import java.util.List;

/**
 * FR Target Face request.
 */
public record FrTargetFaceRequest(
    String name,
    LocalDateTime birthdate,
    String description,
    Gender gender,
    Integer frListId,
    List<Integer> mediaIds) {
}
