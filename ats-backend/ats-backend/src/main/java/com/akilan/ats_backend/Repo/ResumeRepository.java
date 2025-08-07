package com.akilan.ats_backend.Repo;

import com.akilan.ats_backend.Entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
    Optional<Resume> findByApplicantId(Long applicantId);
}