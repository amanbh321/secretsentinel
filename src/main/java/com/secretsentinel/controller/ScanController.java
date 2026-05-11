package com.secretsentinel.controller;

import com.secretsentinel.model.ScanJob;
import com.secretsentinel.model.ScanRequest;
import com.secretsentinel.model.ScanResponse;
import com.secretsentinel.service.ScanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/scan")
@RequiredArgsConstructor
public class ScanController {

    private final ScanService scanService;

    @PostMapping
    public ResponseEntity<ScanResponse> submitScan(@Valid @RequestBody ScanRequest request) {
        ScanJob job = scanService.submitScan(request);
        ScanResponse response = new ScanResponse(
            job.getId(),
            job.getStatus().name(),
            "Scan job queued successfully"
        );
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @GetMapping("/{jobId}")
    public ResponseEntity<ScanJob> getJobStatus(@PathVariable UUID jobId) {
        return scanService.getJobById(jobId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}