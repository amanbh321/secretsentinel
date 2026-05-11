package com.secretsentinel.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScanRequest {

    @NotBlank(message = "Repository URL cannot be blank")
    @Pattern(
        regexp = "^https://github\\.com/[a-zA-Z0-9_.-]+/[a-zA-Z0-9_.-]+$",
        message = "Must be a valid GitHub repository URL"
    )
    private String repositoryUrl;
}