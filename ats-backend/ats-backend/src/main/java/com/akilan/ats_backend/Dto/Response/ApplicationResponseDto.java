package com.akilan.ats_backend.Dto.Response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationResponseDto {
    private Long id;
    private String jobTitle;
    private String status;
    private LocalDate appliedDate;
}

