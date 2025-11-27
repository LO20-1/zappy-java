package id.zappy.server.lite.controller;

import id.zappy.server.lite.model.request.ReportRequest;
import id.zappy.server.lite.model.request.ReportSearchRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BasePageResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.ReportResponse;
import id.zappy.server.lite.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * The type Report controller.
 */
@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping
    @Operation(summary = "Get all reports", description = "Retrieve a list of all reports")
    public ResponseEntity<BaseListResponse<ReportResponse>> getAllReports() {
        BaseListResponse<ReportResponse> response = reportService.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a report by ID", description = "Retrieve a report by its ID")
    public ResponseEntity<BaseValueResponse<ReportResponse>> getReportById(@PathVariable Integer id) {
        BaseValueResponse<ReportResponse> response = reportService.findById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @Operation(summary = "Create a new report", description = "Create a new report")
    public ResponseEntity<BaseValueResponse<ReportResponse>> createReport(
            @Valid @RequestBody ReportRequest request) {
        BaseValueResponse<ReportResponse> response = reportService.save(request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a report by ID", description = "Delete a report by its ID")
    public ResponseEntity<BaseResponse> deleteReport(@PathVariable Integer id) {
        BaseResponse response = reportService.deleteById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/search")
    @Operation(summary = "Search reports by field license plate value", description = "Search reports based on the search field")
    public ResponseEntity<BasePageResponse<ReportResponse>> searchReports(
            @RequestBody ReportSearchRequest request,
            @ParameterObject Pageable pageable) {
        BasePageResponse<ReportResponse> response = reportService.search(request, pageable);
        return ResponseEntity.ok(response);
    }
}
