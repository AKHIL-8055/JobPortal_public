package com.example.job_portal.Repository;


import com.example.job_portal.Model.JobProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

//@Repository
//public interface JobProviderRepository extends JpaRepository<JobProvider, Long> {
//    boolean findByphoneNumber(int mobileNumber);
//}



@Repository
public interface JobProviderRepository extends JpaRepository<JobProvider, Long> {
    Optional<JobProvider> findByPhoneNumber(String mobileNumber);
}
