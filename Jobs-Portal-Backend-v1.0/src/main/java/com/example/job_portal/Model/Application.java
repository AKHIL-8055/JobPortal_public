//package com.example.job_portal.Model;
//
//import jakarta.persistence.*;
//import lombok.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "applications",
//        uniqueConstraints = @UniqueConstraint(columnNames = {"job_id", "seeker_id"}))
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class Application {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer applicationId;
//
//    @ManyToOne
//    @JoinColumn(name = "job_id", nullable = false)
//    private Job job;
//
//    @ManyToOne
//    @JoinColumn(name = "seeker_id", nullable = false)
//    private JobSeeker seeker;
//
//
//    private String status; // Pending, Shortlisted, Hired, Rejected
//    private LocalDateTime appliedAt;
//    private LocalDateTime shortlistedAt;
//    private LocalDateTime hiredAt;
//    private LocalDateTime rejectedAt;
//}


package com.example.job_portal.Model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications",
        uniqueConstraints = @UniqueConstraint(columnNames = {"job_id", "seeker_id"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer applicationId;

    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @ManyToOne
    @JoinColumn(name = "seeker_id", nullable = false)
    private JobSeeker seeker;   // ✅ renamed from SeekerId → seeker

    private String status; // Pending, Shortlisted, Hired, Rejected

    private LocalDateTime appliedAt;
    private LocalDateTime shortlistedAt;
    private LocalDateTime hiredAt;
    private LocalDateTime rejectedAt;
}
