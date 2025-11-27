package id.zappy.server.controller;

import id.zappy.server.entity.elastic.FaceRecognitionEntity;
import id.zappy.server.model.request.FrHistoryRequest;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.service.FrHistoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * The type FR History controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/fr/history")
public class FrHistoryController {

    private final FrHistoryService frHistoryService;

    /**
     * Retrieves the details of a FR history.
     *
     * @param request the request to send
     * @return the response entity containing the list of face recognition entity
     */
    @Operation(summary = "Get fr history with filter")
    @ApiResponse(responseCode = "200", description = "FR Target Face retrieved successfully",
        content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = BaseValueResponse.class)))
    @ApiResponse(responseCode = "500", description = "Internal server error")
    @GetMapping
    public ResponseEntity<BaseValueResponse<List<FaceRecognitionEntity>>> getFrHistoryList(
        FrHistoryRequest request) {
        BaseValueResponse<List<FaceRecognitionEntity>> response = frHistoryService
            .getFrHistoryList(request);
        return ResponseEntity.ok(response);
    }
}
