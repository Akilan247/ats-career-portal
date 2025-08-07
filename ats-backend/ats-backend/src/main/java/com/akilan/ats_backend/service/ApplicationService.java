package com.akilan.ats_backend.service;

import com.akilan.ats_backend.Dto.Request.ApplicationRequestDto;
import com.akilan.ats_backend.Dto.Request.ApplicationStatusHistoryRequestDto;
import com.akilan.ats_backend.Dto.Response.ApplicationResponseDto;
import com.akilan.ats_backend.Entity.*;
import com.akilan.ats_backend.Repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ApplicantRepository applicantRepository;
    private final JobRepository jobRepository;
    private final UsersRepository usersRepository;
    private final ApplicationStatusHistoryRepository historyRepository;
    public ResponseEntity<ApplicationResponseDto> applyForJob(ApplicationRequestDto dto) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        System.out.println("user name==>"+username);
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println("User==>"+user.getUsername());

        Applicant applicant = applicantRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Applicant not found"));
        System.out.println("applicant"+applicant.getFullName());
        // 3) Find job
        Job job = jobRepository.findById(dto.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // 4) Prevent duplicates (app + job)
        if (applicationRepository.existsByApplicantAndJob(applicant, job)) {
            throw new RuntimeException("Already applied for this job!");
        }

        // 5) Create application
        Application application = Application.builder()
                .applicant(applicant)
                .job(job)
                .appliedDate(LocalDate.now())
                .status(ApplicationStatus.APPLIED)
                .build();

        Application savedApplication = applicationRepository.save(application);

        // 6) Status history
        ApplicationStatusHistory history = ApplicationStatusHistory.builder()
                .application(savedApplication)
                .status(ApplicationStatus.APPLIED)
                .changedAt(LocalDateTime.now())
                .changedBy(applicant.getFullName() != null ? applicant.getFullName() : user.getUsername())
                .build();

        historyRepository.save(history);

        return ResponseEntity.ok(convertToDto(savedApplication));
    }


    public ResponseEntity<List<ApplicationResponseDto>> getMyApplications() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = (Users) usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Applicant applicant = applicantRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Applicant not found"));

        List<Application> applications = applicationRepository.findByApplicant(applicant);

        List<ApplicationResponseDto> applicationResponseDtos = new ArrayList<>();

        for(Application application : applications){
            applicationResponseDtos.add(convertToDto(application));
        }

        return ResponseEntity.ok(applicationResponseDtos);
    }

    public ResponseEntity<ApplicationResponseDto> updateApplicationStatus(Long applicationId, ApplicationStatusHistoryRequestDto dto) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        // Update status
        application.setStatus(dto.getStatus());
        applicationRepository.save(application);

        // Add status history
        ApplicationStatusHistory history = ApplicationStatusHistory.builder()
                .application(application)
                .status(dto.getStatus())
                .changedBy(dto.getChangedBy() != null ? dto.getChangedBy() : "System")
                .changedAt(LocalDateTime.now())
                .build();

        historyRepository.save(history);

        return ResponseEntity.ok(convertToDto(application));
    }

    public ResponseEntity<List<ApplicationResponseDto>> getApplicationsByJob(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        List<ApplicationResponseDto> applications = applicationRepository.findByJob(job).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(applications);
    }

    private ApplicationResponseDto convertToDto(Application application) {
        return ApplicationResponseDto.builder()
                .id(application.getId())
                .jobTitle(application.getJob().getTitle())
                .status(application.getStatus().name())
                .appliedDate(application.getAppliedDate())
                .build();
    }
}
