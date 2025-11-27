package id.zappy.server.model.request;


/**
 * The type FR list request.
 */
public record FrListSearchRequest(
    String name, String color,
    String globalSearch
) {
}
