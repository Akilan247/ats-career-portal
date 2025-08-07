package com.akilan.ats_backend.Dto.Request;

import com.akilan.ats_backend.Entity.ApplicationStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationStatusHistoryRequestDto {
    private Long applicationId;
    private ApplicationStatus status;
    private String changedBy; // This can also be extracted from authenticated admin
}

