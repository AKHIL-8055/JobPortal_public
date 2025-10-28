package com.example.job_portal.Model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "job_providers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer providerId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(unique = true, length = 12, nullable = false)
    private String aadhaarNumber;

    @Column(unique = true, length = 15, nullable = false)
    private String phoneNumber;

    @Column(unique = true)
    private String email;

    private String passwordHash;
    private String organizationName;

    @Column(nullable = false)
    private String address;

    private String pincode;
    private String businessType;
    private String gstNumber;
    private String profilePhotoUrl;



}

