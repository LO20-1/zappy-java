package id.zappy.server.lite.controller;

import id.zappy.server.lite.model.request.SnapshotChartRequest;
import id.zappy.server.lite.model.request.SnapshotRequest;
import id.zappy.server.lite.model.request.SnapshotSearchRequest;
import id.zappy.server.lite.model.response.BasePageResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.SnapshotChartResponse;
import id.zappy.server.lite.model.response.SnapshotResponse;
import id.zappy.server.lite.service.SnapshotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * The type Snapshot controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/snapshots")
public class SnapshotController {

    private final SnapshotService snapshotService;

    @Operation(summary = "Get snapshot by ID", description = "Retrieve a snapshot by its ID.")
    @GetMapping("/{id}")
    public ResponseEntity<BaseValueResponse<SnapshotResponse>> getSnapshotById(
            @Parameter(description = "ID of the snapshot to be retrieved") @PathVariable Integer id) {
        BaseValueResponse<SnapshotResponse> response = snapshotService.findById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update snapshot by ID", description = "Update a snapshot by its ID.")
    @PutMapping("/{id}")
    public ResponseEntity<BaseValueResponse<SnapshotResponse>> updateSnapshot(
            @Parameter(description = "ID of the snapshot to be updated") @PathVariable Integer id,
            @RequestBody @Valid SnapshotRequest request) {
        BaseValueResponse<SnapshotResponse> response = snapshotService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search snapshots", description = "Search for snapshots based on search criteria.")
    @PostMapping("/search")
    public ResponseEntity<BasePageResponse<SnapshotResponse>> searchSnapshots(
            @RequestBody SnapshotSearchRequest request,
            @PageableDefault(sort = "capturedOn", direction = Sort.Direction.DESC)
            @ParameterObject Pageable pageable) {
        BasePageResponse<SnapshotResponse> response = snapshotService.search(request, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search snapshots", description = "Search for snapshots based on search criteria.")
    @PostMapping("/stats")
    public ResponseEntity<BaseValueResponse<SnapshotChartResponse>> generateChart(
            @RequestBody @Valid SnapshotChartRequest request) {
        BaseValueResponse<SnapshotChartResponse> response = snapshotService.generateChart(request);
        return ResponseEntity.ok(response);
    }
}