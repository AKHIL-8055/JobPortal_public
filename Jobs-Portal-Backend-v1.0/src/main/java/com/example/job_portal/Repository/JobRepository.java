//package com.example.job_portal.Repository;
//
//
//import com.example.job_portal.Model.Job;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface JobRepository extends JpaRepository<Job, Long> {
//    List<Job> findByProvider(Long providerId);
//}


package com.example.job_portal.Repository;


import com.example.job_portal.Model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByProviderProviderId(Long providerId);

    @Query("""
        SELECT j FROM Job j 
        WHERE LOWER(j.title) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(j.description) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(j.location) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(j.pincode) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(j.skillsRequired) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(j.jobCategory) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(j.workType) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(j.benefits) LIKE LOWER(CONCAT('%', :query, '%'))
    """)
    List<Job> searchJobsByAllFields(String query);

    @Query("""
        SELECT j FROM Job j
        WHERE (:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%')))
          AND (:experienceRequired IS NULL OR j.experienceRequired = :experienceRequired)
          AND (:jobCategory IS NULL OR LOWER(j.jobCategory) LIKE LOWER(CONCAT('%', :jobCategory, '%')))
          AND (:workType IS NULL OR LOWER(j.workType) LIKE LOWER(CONCAT('%', :workType, '%')))
          AND (:salaryMin IS NULL OR j.salaryMin >= :salaryMin)
          AND (:postedAfter IS NULL OR j.postedAt >= :postedAfter)
    """)
    List<Job> filterJobs(
            String location,
            Integer experienceRequired,
            String jobCategory,
            String workType,
            Double salaryMin,
            LocalDateTime postedAfter
    );
}