package id.zappy.server.controller;


import id.zappy.server.model.dto.FrListDto;
import id.zappy.server.model.request.FrListRequest;
import id.zappy.server.model.request.FrListSearchRequest;
import id.zappy.server.model.response.BaseListResponse;
import id.zappy.server.model.response.BasePageResponse;
import id.zappy.server.model.response.BaseResponse;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.service.FrListService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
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
 * Controller class for FR List.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/fr/fr-list")
public class FrListController {

    private final FrListService frListService;

    @Operation(summary = "Create a new FR List",
        description = "Create a new FR List based on the provided request data.")
    @ApiResponse(responseCode = "201", description = "Successfully created FR List",
        content = @Content(schema = @Schema(implementation = BaseValueResponse.class)))
    @PostMapping
    public ResponseEntity<BaseValueResponse<FrListDto>> createFrList(
        @RequestBody @Valid FrListRequest request) {
        BaseValueResponse<FrListDto> response = frListService.createFrList(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get all of FR List",
        description = "Retrieve all of FR List to provide dropdown option.")
    @ApiResponse(responseCode = "200", description = "Successfully retrieve FR List",
        content = @Content(schema = @Schema(implementation = BaseListResponse.class)))
    @GetMapping
    public ResponseEntity<BaseListResponse<FrListDto>> getFrList() {
        BaseListResponse<FrListDto> response = frListService.getFrList();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Update an existing FR List",
        description = "Update the FR List based on the given ID and request data.")
    @ApiResponse(responseCode = "200", description = "Successfully updated FR List",
        content = @Content(schema = @Schema(implementation = BaseValueResponse.class)))
    @ApiResponse(responseCode = "404", description = "FR List not found")
    @PutMapping("/{id}")
    public ResponseEntity<BaseValueResponse<FrListDto>> updateFrList(
        @PathVariable(name = "id") Integer id, @RequestBody FrListRequest request) {
        BaseValueResponse<FrListDto> response = frListService.updateFrList(id, request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Delete an FR List",
        description = "Delete the FR List identified by the given ID.")
    @ApiResponse(responseCode = "204", description = "Successfully deleted FR List")
    @ApiResponse(responseCode = "404", description = "FR List not found")
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse> deleteFrList(
        @PathVariable(name = "id") Integer id) {
        BaseResponse response = frListService.deleteFrList(id);
        return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
    }

    @Operation(summary = "Get by ID", description = "Get FR List by the provided ID.")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved FR List",
        content = @Content(schema = @Schema(implementation = BaseValueResponse.class)))
    @ApiResponse(responseCode = "404", description = "FR List not found")
    @GetMapping("/{id}")
    public ResponseEntity<BaseValueResponse<FrListDto>> getFrListById(
        @PathVariable(name = "id") Integer id) {
        BaseValueResponse<FrListDto> response = frListService.getFrListById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(summary = "Search FR Lists",
        description = "Search for FR Lists using the provided filters for name and color.")
    @ApiResponse(responseCode = "200",
        description = "Successfully retrieved FR List search results",
        content = @Content(schema = @Schema(implementation = BasePageResponse.class)))
    @PostMapping("/search")
    public ResponseEntity<BasePageResponse<FrListDto>> searchFrList(
        @RequestBody FrListSearchRequest request, @ParameterObject Pageable pageable) {
        BasePageResponse<FrListDto> response = frListService.searchFrList(request, pageable);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
