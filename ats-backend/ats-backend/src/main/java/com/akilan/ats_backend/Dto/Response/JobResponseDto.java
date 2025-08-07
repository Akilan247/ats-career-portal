package com.akilan.ats_backend.Dto.Response;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobResponseDto {
    private Long id;
    private String title;
    private String description;
    private String location;
    private String type;
    private String companyName;
    private LocalDate postedDate;
    private String salaryRange;
    private String experienceLevel;
    private String qualifications;
    private String responsibilities;
}
