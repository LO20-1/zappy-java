package id.zappy.server.model.request;

import id.zappy.server.model.enums.Gender;

/**
 * FR Target Face search request.
 */
public record FrTargetFaceSearchRequest(
    String name,
    String description,
    Gender gender,
    String frListName,
    String globalSearch) {
}
