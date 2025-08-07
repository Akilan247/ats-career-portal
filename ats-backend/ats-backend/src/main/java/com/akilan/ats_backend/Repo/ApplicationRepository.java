package com.akilan.ats_backend.Repo;

import com.akilan.ats_backend.Dto.Response.ApplicationResponseDto;
import com.akilan.ats_backend.Entity.Applicant;
import com.akilan.ats_backend.Entity.Application;
import com.akilan.ats_backend.Entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByApplicantId(Long applicantId);
    List<Application> findByJobId(Long jobId);

    List<Application> findByApplicant(Applicant applicant);

    List<Application> findByJob(Job job);

    boolean existsByApplicantAndJob(Applicant applicant, Job job);
}
