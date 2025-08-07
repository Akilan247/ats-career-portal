package com.akilan.ats_backend.Entity;


import jakarta.persistence.*;
import lombok.*;
import org.w3c.dom.Text;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String location;

    private String type; // e.g. "Full-Time", "Part-Time", "Internship"

    private LocalDate postedDate;

    private String companyName;

    private String experienceLevel;
    private String salaryRange;

    @Column(columnDefinition = "TEXT")
    private String qualifications;

    @Column(columnDefinition = "TEXT")
    private String responsibilities;
    private boolean active = true;

    // One-to-Many: Applications for this job
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
    private List<Application> applications;

}
