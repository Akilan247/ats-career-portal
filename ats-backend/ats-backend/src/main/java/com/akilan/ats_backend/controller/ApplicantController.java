package com.akilan.ats_backend.controller;

import com.akilan.ats_backend.Dto.Request.ApplicantRequestDto;
import com.akilan.ats_backend.Dto.Response.ApplicantResponseDto;
import com.akilan.ats_backend.service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applicants")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;

    @PostMapping("/update")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApplicantResponseDto> updateApplicant(@RequestBody ApplicantRequestDto dto) {
        return applicantService.updateApplicant(dto);
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApplicantResponseDto> getMyApplicantProfile() {
        return applicantService.getMyApplicantProfile();
    }

}
