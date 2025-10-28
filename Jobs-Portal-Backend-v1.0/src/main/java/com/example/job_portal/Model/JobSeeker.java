package com.example.job_portal.Model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "job_seekers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobSeeker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer seekerId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(unique = true, length = 12, nullable = false)
    private String aadhaarNumber;

    @Column(unique = true, length = 15, nullable = false)
    private String phoneNumber;

    @Column(unique = true)
    private String email;

    private String passwordHash;

    @Column(nullable = false)
    private String address;

    private String experience;
    private String pincode;
    private LocalDate dateOfBirth;
    private String gender;
    private String skills;
    private Integer experienceYears;
    private String languages;
    private String profilePhotoUrl;
    private String bio;

}
