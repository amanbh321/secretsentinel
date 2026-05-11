package com.secretsentinel.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class ScanResponse {
    private UUID jobId;
    private String status;
    private String message;
}