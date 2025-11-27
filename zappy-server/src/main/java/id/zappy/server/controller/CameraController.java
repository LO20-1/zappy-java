package id.zappy.server.controller;

import id.zappy.server.model.dto.CameraDto;
import id.zappy.server.model.request.CreateCameraRequest;
import id.zappy.server.model.request.DeleteRequest;
import id.zappy.server.model.request.UpdateCameraRequest;
import id.zappy.server.model.request.integration.zappyai.InitInferenceRequest;
import id.zappy.server.model.request.integration.zappyai.StreamInferenceRequest;
import id.zappy.server.model.response.BaseListResponse;
import id.zappy.server.model.response.BaseResponse;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.service.CameraService;
import id.zappy.server.service.integration.zappyai.AiService;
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
 * Controller class for camera module.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/camera")
public class CameraController {

    private final CameraService cameraService;

    private final AiService aiService;

    @GetMapping("/{id}")
    @Operation(summary = "Get by id", description = "Get camera by id")
    public ResponseEntity<BaseValueResponse<CameraDto>> getCameraById(
        @PathVariable("id") Integer id) {
        return ResponseEntity.ok(cameraService.findCameraById(id));
    }

    @GetMapping
    @Operation(summary = "Get all", description = "Get all cameras")
    public ResponseEntity<BaseListResponse<CameraDto>> findAllCameras() {
        return ResponseEntity.ok(cameraService.findAllCameras());
    }

    @PostMapping
    @Operation(summary = "Create a new camera", description = "Create a new camera")
    public ResponseEntity<BaseValueResponse<CameraDto>> createCamera(
        @RequestBody CreateCameraRequest request) {
        return ResponseEntity.ok(cameraService.addNewCamera(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a camera", description = "Update a camera")
    public ResponseEntity<BaseValueResponse<CameraDto>> updateCamera(
        @RequestBody @Valid UpdateCameraRequest request,
        @PathVariable("id") Integer id) {
        return ResponseEntity.ok(cameraService.updateCamera(request, id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete camera by id", description = "delete camera by id")
    public ResponseEntity<BaseValueResponse<Integer>> deleteCameraById(
        @PathVariable("id") Integer id) {
        return ResponseEntity.ok(cameraService.deleteCamera(id));
    }

    @DeleteMapping
    @Operation(summary = "Delete batch camera", description = "delete batch camera")
    public ResponseEntity<BaseListResponse<Integer>> deleteBatchCamera(
        @RequestBody DeleteRequest request) {
        return ResponseEntity.ok(cameraService.deleteBatchCamera(request));
    }

    @PostMapping("/{id}/ai-start")
    @Operation(summary = "Start AI Process",
        description = "Starts an AI process on the camera with the given request")
    public ResponseEntity<BaseResponse> startAiProcess(
        @RequestBody InitInferenceRequest request) {
        return ResponseEntity.ok(aiService.start(request));
    }

    @PostMapping("/{id}/ai-stop")
    @Operation(summary = "Stop AI Process",
        description = "Stops the AI process on the camera with the given name")
    public ResponseEntity<BaseResponse> stopAiProcess(@PathVariable String name) {
        return ResponseEntity.ok(aiService.stop(name));
    }

    @PostMapping("/{id}/ai-stream-attribute")
    @Operation(summary = "Update AI Attributes",
        description = "Add or update ai attributes for stream")
    public ResponseEntity<BaseResponse> streamAttribute(
        @RequestBody StreamInferenceRequest request) {
        return ResponseEntity.ok(aiService.stream(request));
    }

}