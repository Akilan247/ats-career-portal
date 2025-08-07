package com.akilan.ats_backend.Dto.Response;

import com.akilan.ats_backend.Entity.ApplicationStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationStatusHistoryResponseDto {
    private ApplicationStatus status;
    private String changedBy;
    private LocalDateTime changedAt;
}

