package com.akilan.ats_backend.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Applicant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String fullName;

    private String phone;

    private LocalDate dateOfBirth;

    private String educationLevel;

    private String experience;

    private String skills; // You can convert to @ElementCollection if needed

    private String currentLocation;

    private String preferredJobType;

    private String profileSummary;

    // One-to-One relationship with Users
    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", unique = true, nullable = false)
    private Users user;

    // One-to-One with Resume
    @OneToOne(mappedBy = "applicant", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Resume resume;

    // One-to-Many: Applications made by this applicant
    @OneToMany(mappedBy = "applicant", cascade = CascadeType.ALL)
    private List<Application> applications;

}

