package com.akilan.ats_backend.Repo;

import com.akilan.ats_backend.Entity.Applicant;
import com.akilan.ats_backend.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApplicantRepository extends JpaRepository<Applicant, Long> {
    Optional<Applicant> findByUserId(Long userId);

    Optional<Applicant> findByUser(Users user);
}
