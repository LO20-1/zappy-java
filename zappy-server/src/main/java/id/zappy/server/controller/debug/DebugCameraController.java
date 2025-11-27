package id.zappy.server.controller.debug;

import id.zappy.server.model.request.integration.zappyai.InitInferenceRequest;
import id.zappy.server.model.request.integration.zappyai.StreamInferenceRequest;
import id.zappy.server.model.response.BaseResponse;
import id.zappy.server.service.integration.zappyai.AiService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller class for camera module.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/debug/camera")
public class DebugCameraController {

    private final AiService aiService;

    @PostMapping("/start")
    @Operation(summary = "Start AI Process",
        description = "Starts an AI process on the camera with the given request")
    public ResponseEntity<BaseResponse> startAiProcess(
        @RequestBody InitInferenceRequest request) {
        return ResponseEntity.ok(aiService.start(request));
    }

    @PostMapping("/stop")
    @Operation(summary = "Stop AI Process",
        description = "Stops the AI process on the camera with the given name")
    public ResponseEntity<BaseResponse> stopAiProcess(@PathVariable String name) {
        return ResponseEntity.ok(aiService.stop(name));
    }

    @PostMapping("/stream")
    @Operation(summary = "Update AI Attributes",
        description = "Add or update ai attributes for stream")
    public ResponseEntity<BaseResponse> streamAttribute(
        @RequestBody StreamInferenceRequest request) {
        return ResponseEntity.ok(aiService.stream(request));
    }
}
