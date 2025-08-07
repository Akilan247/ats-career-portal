package com.akilan.ats_backend.Dto.Response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeResponseDto {
    private Long id;
    private String fileName;
    private String fileType;
}