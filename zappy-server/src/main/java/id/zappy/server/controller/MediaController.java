package id.zappy.server.controller;

import id.zappy.server.model.dto.UploadMediaDto;
import id.zappy.server.model.request.UploadMediaRequest;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.service.MediaService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Media Controller Class.
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("panel/media")
public class MediaController {

    private final MediaService mediaService;

    @Operation(summary = "Generate Upload Pre-signed Url",
        description = "Generate Upload Pre-signed Url")
    @PostMapping()
    public ResponseEntity<BaseValueResponse<UploadMediaDto>> generateUploadPresignedUrl(
        @RequestBody(required = true) UploadMediaRequest request) {
        return ResponseEntity.ok(mediaService.generateUploadUrl(request));
    }
}
