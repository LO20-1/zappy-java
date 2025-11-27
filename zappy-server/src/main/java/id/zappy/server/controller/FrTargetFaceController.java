package id.zappy.server.controller;

import id.zappy.server.model.dto.FrTargetFaceDto;
import id.zappy.server.model.request.FrTargetFaceRequest;
import id.zappy.server.model.request.FrTargetFaceSearchRequest;
import id.zappy.server.model.response.BasePageResponse;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.service.FrTargetFaceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * The type FR Target Face controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/fr/target-face")
public class FrTargetFaceController {

    private final FrTargetFaceService frTargetFaceService;

    /**
     * Retrieves the details of a specific FR Target Face by its ID.
     *
     * @param id the ID of the FR Target Face to retrieve
     * @return the response entity containing the details of the FR Target Face
     */
    @Operation(summary = "Get details of a specific FR Target Face")
    @ApiResponse(responseCode = "200", description = "FR Target Face retrieved successfully",
        content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = BaseValueResponse.class)))
    @ApiResponse(responseCode = "404", description = "FR Target Face not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    @GetMapping("/{id}")
    public ResponseEntity<BaseValueResponse<FrTargetFaceDto>> getFrTargetFaceById(
        @PathVariable("id") Integer id) {
        BaseValueResponse<FrTargetFaceDto> response = frTargetFaceService.getFrTargetFace(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Creates a new FR Target Face with media details.
     *
     * @param request the FR Target Face creation request
     * @return the response entity containing the created FR Target Face details
     */
    @Operation(summary = "Create a new FR Target Face with media details")
    @ApiResponse(responseCode = "200", description = "FR Target Face created successfully",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = BaseValueResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    @PostMapping
    public ResponseEntity<BaseValueResponse<FrTargetFaceDto>> createFrTargetFace(
            @RequestBody FrTargetFaceRequest request) {
        BaseValueResponse<FrTargetFaceDto> response = frTargetFaceService
            .createFrTargetFace(request);
        return ResponseEntity.ok(response);
    }

    /**
     * Updates an existing FR Target Face.
     *
     * @param id the ID of the FR Target Face to update
     * @param request the request body containing updated FR Target Face details
     * @return the response entity containing the updated FR Target Face details
     */
    @Operation(summary = "Update an existing FR Target Face")
    @ApiResponse(responseCode = "200", description = "FR Target Face updated successfully",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = BaseValueResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input")
    @ApiResponse(responseCode = "404", description = "FR Target Face not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    @PutMapping("/{id}")
    public ResponseEntity<BaseValueResponse<FrTargetFaceDto>> updateFrTargetFace(
            @PathVariable("id") Integer id,
            @RequestBody FrTargetFaceRequest request) {
        BaseValueResponse<FrTargetFaceDto> response = frTargetFaceService
            .updateFrTargetFace(id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Deletes an FR Target Face.
     *
     * @param id the ID of the FR Target Face to delete
     * @return the response entity with status 204 (No Content)
     */
    @Operation(summary = "Delete an FR Target Face")
    @ApiResponse(responseCode = "204", description = "FR Target Face deleted successfully")
    @ApiResponse(responseCode = "404", description = "FR Target Face not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFrTargetFace(@PathVariable("id") Integer id) {
        frTargetFaceService.deleteFrTargetFace(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Searches for FR Target Faces based on the provided criteria.
     *
     * @param searchRequest the search criteria for FR Target Faces
     * @return the response entity containing a list of matching FR Target Faces
     */
    @Operation(summary = "Search for FR Target Faces based on criteria")
    @ApiResponse(responseCode = "200", description = "FR Target Faces retrieved successfully",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = BaseValueResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid search criteria")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    @PostMapping("/search")
    public ResponseEntity<BasePageResponse<FrTargetFaceDto>> searchFrTargetFaces(
        @RequestBody FrTargetFaceSearchRequest searchRequest,
        @ParameterObject Pageable pageable) {
        BasePageResponse<FrTargetFaceDto> response = frTargetFaceService
            .searchFrTargetFaces(searchRequest, pageable);
        return ResponseEntity.ok(response);
    }
}
