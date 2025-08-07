package com.akilan.ats_backend.Dto.Request;


import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobRequestDto {
    private String title;
    private String description;
    private String location;
    private String type;
    private String companyName;
    private String salaryRange;
    private String experienceLevel;
    private String qualifications;
    private String responsibilities;
}

