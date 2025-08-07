package com.akilan.ats_backend.Dto;

import com.akilan.ats_backend.Dto.Request.ApplicantRequestDto;
import com.akilan.ats_backend.Dto.Response.ApplicantResponseDto;
import com.akilan.ats_backend.Entity.Applicant;
import com.akilan.ats_backend.Entity.Application;

import java.util.ArrayList;
import java.util.List;

public class ApplicantMapper {

    public static void dtoToEntity(ApplicantRequestDto dto,Applicant applicant) {

        applicant.setFullName(dto.getFullName());
        applicant.setPhone(dto.getPhone());
        applicant.setEducationLevel(dto.getEducationLevel());
        applicant.setExperience(dto.getExperience());
        applicant.setSkills(dto.getSkills());
        applicant.setCurrentLocation(dto.getCurrentLocation());
        applicant.setPreferredJobType(dto.getPreferredJobType());
        applicant.setProfileSummary(dto.getProfileSummary());
        applicant.setDateOfBirth(dto.getDateOfBirth());
    }

    public static ApplicantResponseDto entityToResponse(Applicant applicant) {

        return ApplicantResponseDto.builder()
                .id(applicant.getId())
                .fullName(applicant.getFullName())
                .phone(applicant.getPhone())
                .educationLevel(applicant.getEducationLevel())
                .experience(applicant.getExperience())
                .skills(applicant.getSkills())
                .currentLocation(applicant.getCurrentLocation())
                .preferredJobType(applicant.getPreferredJobType())
                .profileSummary(applicant.getProfileSummary())
                .dateOfBirth(applicant.getDateOfBirth())
                .build();
    }

    public static List<ApplicantResponseDto> entityToResponse(List<Applicant> applicants){

        List<ApplicantResponseDto> applicantResponseDtos = new ArrayList<>();

        for (Applicant applicant : applicants){
            applicantResponseDtos.add(ApplicantResponseDto
                    .builder()
                    .id(applicant.getId())
                    .fullName(applicant.getFullName())
                    .currentLocation(applicant.getCurrentLocation())
                    .preferredJobType(applicant.getPreferredJobType())
                    .educationLevel(applicant.getEducationLevel())
                    .profileSummary(applicant.getProfileSummary())
                    .skills(applicant.getSkills())
                    .experience(applicant.getExperience())
                    .phone(applicant.getPhone())
                    .build());
        }
        return applicantResponseDtos;
    }
}
