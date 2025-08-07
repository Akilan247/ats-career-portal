package com.akilan.ats_backend.service;

import com.akilan.ats_backend.Dto.Request.JobRequestDto;
import com.akilan.ats_backend.Dto.Response.JobResponseDto;
import com.akilan.ats_backend.Entity.Job;
import com.akilan.ats_backend.Repo.JobRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;

    public ResponseEntity<JobResponseDto> createJob(JobRequestDto dto) {
        Job job = Job.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .location(dto.getLocation())
                .type(dto.getType())
                .companyName(dto.getCompanyName())
                .postedDate(LocalDate.now())
                .salaryRange(dto.getSalaryRange())
                .experienceLevel(dto.getExperienceLevel())
                .responsibilities(dto.getResponsibilities())
                .qualifications(dto.getQualifications())
                .active(true)
                .build();

        Job savedJob = jobRepository.save(job);

        return ResponseEntity.ok(convertToDto(savedJob));
    }

    public ResponseEntity<JobResponseDto> updateJob(Long id, JobRequestDto dto) {
        Job job = jobRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Job not found with id: " + id));


        ObjectMapper objectMapper = new ObjectMapper();

        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setLocation(dto.getLocation());
        job.setType(dto.getType());
        job.setSalaryRange(dto.getSalaryRange());
        job.setExperienceLevel(dto.getExperienceLevel());
        job.setCompanyName(dto.getCompanyName());
        job.setQualifications(dto.getQualifications());
        job.setResponsibilities(dto.getResponsibilities());

        jobRepository.save(job);

        return ResponseEntity.ok(convertToDto(job));
    }

    public ResponseEntity<List<JobResponseDto>> getAllJobs() {
        List<JobResponseDto> jobs = jobRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(jobs);
    }

    public ResponseEntity<JobResponseDto> getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + id));

        return ResponseEntity.ok(convertToDto(job));
    }

    private JobResponseDto convertToDto(Job job) {
        return JobResponseDto.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .location(job.getLocation())
                .type(job.getType())
                .companyName(job.getCompanyName())
                .postedDate(job.getPostedDate())
                .salaryRange(job.getSalaryRange())
                .experienceLevel(job.getExperienceLevel())
                .qualifications(job.getQualifications())
                .responsibilities(job.getResponsibilities())
                .build();
    }

    public ResponseEntity<String> deleteById(Long jobId) {
        jobRepository.deleteById(jobId);
        return ResponseEntity.ok("Successfully Deleted..");
    }
}
