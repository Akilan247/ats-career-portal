package com.akilan.ats_backend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String changedBy; // Admin/Recruiter name or system tag

    private LocalDateTime changedAt;

    @ManyToOne
    @JoinColumn(name = "application_id")
    private Application application;
}

