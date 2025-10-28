//package com.example.job_portal.Repository;
//
//import com.example.job_portal.Model.Application;
//import com.example.job_portal.Model.Job;
//import com.example.job_portal.Model.JobProvider;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//
//@Repository
//public interface ApplicationRepository extends JpaRepository<Application, Long> {
//    List<Application> findBySeeker(Long Seeker);
//    List<Application> findByJob_Provider(JobProvider provider);
//}



package com.example.job_portal.Repository;

import com.example.job_portal.Model.Application;
import com.example.job_portal.Model.JobProvider;
import com.example.job_portal.Model.JobSeeker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findBySeeker(JobSeeker seeker);

    List<Application> findByJob_Provider(JobProvider provider);


    List<Application> findByJobJobId(int jobId);

}
