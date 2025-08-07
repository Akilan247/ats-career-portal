package com.akilan.ats_backend.Repo;

import com.akilan.ats_backend.Dto.Response.ApplicantResponseDto;
import com.akilan.ats_backend.Entity.Applicant;
import com.akilan.ats_backend.Entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job,Long> {

}
