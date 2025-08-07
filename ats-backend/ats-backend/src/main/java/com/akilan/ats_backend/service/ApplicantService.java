package com.akilan.ats_backend.service;

import com.akilan.ats_backend.Dto.ApplicantMapper;
import com.akilan.ats_backend.Dto.Response.ApplicantResponseDto;
import com.akilan.ats_backend.Dto.Request.ApplicantRequestDto;
import com.akilan.ats_backend.Entity.Applicant;
import com.akilan.ats_backend.Entity.Job;
import com.akilan.ats_backend.Entity.Users;
import com.akilan.ats_backend.Repo.ApplicantRepository;
import com.akilan.ats_backend.Repo.JobRepository;
import com.akilan.ats_backend.Repo.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ApplicantService {

    private final ApplicantRepository applicantRepository;
    private final UsersRepository usersRepository;
    private final JobRepository jobRepository;

    public ResponseEntity<ApplicantResponseDto> createApplicant(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = (Users) usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<Applicant> optionalApplicant = applicantRepository.findByUser(user);

        if (optionalApplicant.isPresent()) {

            Applicant existing = optionalApplicant.get();
            return ResponseEntity.ok(ApplicantMapper.entityToResponse(existing));
        }

        Applicant applicant = new Applicant();
        applicant.setUser(user);
        applicant.setFullName(username);
        applicant.setPhone("Enter phone no");
        applicant.setEducationLevel("Enter eduation level");
        applicant.setExperience("update education");
        applicant.setSkills("update skill");
        applicant.setCurrentLocation("update location");
        applicant.setPreferredJobType("Update job type");
        applicant.setProfileSummary("update profile summary");
        applicant.setDateOfBirth(null);

        Applicant saved = applicantRepository.save(applicant);

        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/applicants/me")
                .build()
                .toUri();

        return ResponseEntity.created(location).body(ApplicantMapper.entityToResponse(saved));

    }
    public ResponseEntity<ApplicantResponseDto> updateApplicant(ApplicantRequestDto dto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = (Users) usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Optional<Applicant> optionalApplicant = applicantRepository.findByUser(user);

        Applicant applicant = optionalApplicant.orElseGet(() -> {
            Applicant newApplicant = new Applicant();
            newApplicant.setUser(user);
            return newApplicant;
        });

        ApplicantMapper.dtoToEntity(dto,applicant);

        Applicant saved = applicantRepository.save(applicant);

        ApplicantResponseDto response = ApplicantMapper.entityToResponse(saved);

        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ApplicantResponseDto> getMyApplicantProfile() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = (Users) usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Applicant applicant = applicantRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Applicant profile not found"));

        ApplicantResponseDto response = ApplicantMapper.entityToResponse(applicant);

        return ResponseEntity.ok(response);
    }

    public Applicant createApplicantForUser(Users user) {
        return applicantRepository.findByUser(user).orElseGet(() -> {
            Applicant applicant = new Applicant();
            applicant.setUser(user);
            applicant.setFullName(user.getUsername());               // sensible default
            applicant.setPhone("Enter phone no");
            applicant.setEducationLevel("Enter education level");     // fixed typo
            applicant.setExperience("Update experience");
            applicant.setSkills("Update skills");
            applicant.setCurrentLocation("Update location");
            applicant.setPreferredJobType("Update job type");
            applicant.setProfileSummary("Update profile summary");
            applicant.setDateOfBirth(null);

            return applicantRepository.save(applicant);
        });
    }

}
