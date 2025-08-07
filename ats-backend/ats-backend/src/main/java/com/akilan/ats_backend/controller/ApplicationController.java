package com.akilan.ats_backend.controller;

import com.akilan.ats_backend.Dto.Request.ApplicationRequestDto;
import com.akilan.ats_backend.Dto.Request.ApplicationStatusHistoryRequestDto;
import com.akilan.ats_backend.Dto.Response.ApplicationResponseDto;
import com.akilan.ats_backend.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/apply")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApplicationResponseDto> applyForJob(@RequestBody ApplicationRequestDto dto) {
        System.out.println("Apply for job");
        return applicationService.applyForJob(dto);
    }

    @GetMapping("/my-applications")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<ApplicationResponseDto>> getMyApplications() {
        return applicationService.getMyApplications();
    }

    @PutMapping("/status/{applicationId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApplicationResponseDto> updateStatus(@PathVariable Long applicationId, @RequestBody ApplicationStatusHistoryRequestDto dto) {
        return applicationService.updateApplicationStatus(applicationId, dto);
    }

    @GetMapping("/by-job/{jobId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ApplicationResponseDto>> getApplicationsByJob(@PathVariable Long jobId) {
        return applicationService.getApplicationsByJob(jobId);
    }
}
