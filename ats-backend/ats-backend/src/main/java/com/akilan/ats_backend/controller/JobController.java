package com.akilan.ats_backend.controller;

import com.akilan.ats_backend.Dto.Request.JobRequestDto;
import com.akilan.ats_backend.Dto.Response.JobResponseDto;
import com.akilan.ats_backend.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<JobResponseDto> createJob(@RequestBody JobRequestDto dto) {
        return jobService.createJob(dto);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<JobResponseDto> updateJob(@PathVariable Long id, @RequestBody JobRequestDto dto) {
        return jobService.updateJob(id, dto);
    }

    @GetMapping("/all")
    public ResponseEntity<List<JobResponseDto>> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponseDto> getJobById(@PathVariable Long id) {
        return jobService.getJobById(id);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteJobById(@PathVariable("id") Long jobId){
        System.out.println("In Job deleting....."+jobId);
        return jobService.deleteById(jobId);
    }
}
