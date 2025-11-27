package id.zappy.server.model.request;

import jakarta.validation.constraints.NotBlank;

/**
 * The type FR list request.
 */
public record FrListRequest(
    @NotBlank String name,
    @NotBlank String color) {
}
