package com.example.job_portal.Model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer jobId;

    @ManyToOne
    @JoinColumn(name = "provider_id", nullable = false)
    private JobProvider provider;

    @Column(nullable = false, length = 150)
    private String title;

    private String description;
    private String location;
    private String pincode;
    private Double salaryMin;
    private Double salaryMax;
    private String salaryType;
    private String skillsRequired;
    private Integer experienceRequired;
    private String workType;
    private String jobCategory;
    private Integer openings;
    private String benefits;

    private LocalDateTime postedAt;
    private LocalDateTime expiresAt;
}
