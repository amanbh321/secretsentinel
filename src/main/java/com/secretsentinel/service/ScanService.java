package com.secretsentinel.service;

import com.secretsentinel.model.ScanJob;
import com.secretsentinel.model.ScanRequest;
import com.secretsentinel.model.JobStatus;
import com.secretsentinel.repository.ScanJobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScanService {

    private final ScanJobRepository scanJobRepository;

    public ScanJob submitScan(ScanRequest request) {
        ScanJob job = new ScanJob();
        job.setRepositoryUrl(request.getRepositoryUrl());
        job.setStatus(JobStatus.QUEUED);

        ScanJob saved = scanJobRepository.save(job);
        log.info("Scan job created: jobId={} repo={}", saved.getId(), saved.getRepositoryUrl());
        return saved;
    }

    public Optional<ScanJob> getJobById(UUID jobId) {
        return scanJobRepository.findById(jobId);
    }
}