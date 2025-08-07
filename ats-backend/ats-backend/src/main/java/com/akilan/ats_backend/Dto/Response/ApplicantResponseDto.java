package com.akilan.ats_backend.Dto.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicantResponseDto {
    private Long id;
    private String fullName;
    private String phone;
    private String educationLevel;
    private String experience;
    private String skills;
    private String currentLocation;
    private String preferredJobType;
    private String profileSummary;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;
}

