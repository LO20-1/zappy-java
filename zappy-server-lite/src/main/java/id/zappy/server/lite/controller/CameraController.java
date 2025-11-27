package id.zappy.server.lite.controller;

import id.zappy.server.lite.model.request.CameraRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.CameraResponse;
import id.zappy.server.lite.service.CameraService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
 * The type Camera controller.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/cameras")
public class CameraController {

    private final CameraService cameraService;

    @GetMapping
    @Operation(summary = "Get all cameras", description = "Returns a list of all cameras")
    public ResponseEntity<BaseListResponse<CameraResponse>> getAllCameras() {
        return ResponseEntity.ok(cameraService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a camera by ID", description = "Returns a single camera by its ID")
    public ResponseEntity<BaseValueResponse<CameraResponse>> getCameraById(@PathVariable Integer id) {
        return ResponseEntity.ok(cameraService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Create a new camera", description = "Creates a new camera")
    public ResponseEntity<BaseValueResponse<CameraResponse>> createCamera(
            @RequestBody @Valid CameraRequest cameraRequest) {
        return ResponseEntity.ok(cameraService.save(cameraRequest));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a camera by ID", description = "Updates an existing camera by its ID")
    public ResponseEntity<BaseValueResponse<CameraResponse>> updateCamera(
            @PathVariable Integer id,
            @RequestBody CameraRequest cameraRequest) {
        return ResponseEntity.ok(cameraService.update(id, cameraRequest));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a camera by ID", description = "Deletes an existing camera by its ID")
    public ResponseEntity<BaseResponse> deleteCamera(@PathVariable Integer id) {
        return ResponseEntity.ok(cameraService.deleteById(id));
    }

    @PostMapping("/{id}/ai-start")
    @Operation(summary = "Start AI Process", description = "Starts an AI process on the camera with the given ID")
    public ResponseEntity<BaseResponse> startAIProcess(@PathVariable Integer id) {
        return ResponseEntity.ok(cameraService.startAIProcess(id));
    }

    @PostMapping("/{id}/ai-stop")
    @Operation(summary = "Stop AI Process", description = "Stops the AI process on the camera with the given ID")
    public ResponseEntity<BaseResponse> stopAIProcess(@PathVariable Integer id) {
        return ResponseEntity.ok(cameraService.stopAIProcess(id));
    }

}
