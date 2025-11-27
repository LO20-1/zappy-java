package id.zappy.server.lite.controller;

import id.zappy.server.lite.model.request.TagRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.TagResponse;
import id.zappy.server.lite.service.TagService;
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
 * The type Tag controller.
 */
@RestController
@RequestMapping("/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @GetMapping
    @Operation(summary = "Get all tags", description = "Retrieve a list of all tags related to snapshot license plate recognition")
    public ResponseEntity<BaseListResponse<TagResponse>> getAllTags() {
        return ResponseEntity.ok(tagService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a tag by ID", description = "Retrieve a tag by its ID")
    public ResponseEntity<BaseValueResponse<TagResponse>> getTagById(@PathVariable Integer id) {
        BaseValueResponse<TagResponse> tag = tagService.findById(id);
        return ResponseEntity.ok(tag);
    }

    @PostMapping
    @Operation(summary = "Create a new tag", description = "Create a new tag for snapshot license plate recognition")
    public ResponseEntity<BaseValueResponse<TagResponse>> createTag(@RequestBody @Valid TagRequest tag) {
        return ResponseEntity.ok(tagService.save(tag));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a tag", description = "Update an existing tag's information")
    public ResponseEntity<BaseValueResponse<TagResponse>> updateTag(@PathVariable Integer id, @RequestBody TagRequest tag) {
        return ResponseEntity.ok(tagService.update(id, tag));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a tag", description = "Delete a tag by its ID")
    public ResponseEntity<BaseResponse> deleteTag(@PathVariable Integer id) {
        return ResponseEntity.ok(tagService.deleteById(id));
    }
}
