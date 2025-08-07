package com.akilan.ats_backend.Dto.Request;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeRequestDto {
    private Long applicantId;
    private MultipartFile resumeFile;
}