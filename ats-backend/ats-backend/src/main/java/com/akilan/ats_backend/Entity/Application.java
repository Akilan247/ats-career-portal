package com.akilan.ats_backend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate appliedDate;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    // Many-to-One: Many applications can belong to one applicant
    @ManyToOne
    @JoinColumn(name = "applicant_id")
    private Applicant applicant;

    // Many-to-One: Many applications can belong to one job
    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    // One-to-Many: Each application can have a status history
    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL)
    private List<ApplicationStatusHistory> statusHistory;

}
