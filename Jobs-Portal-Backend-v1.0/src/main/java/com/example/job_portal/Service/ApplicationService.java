//package com.example.job_portal.Service;
//
//import com.example.job_portal.Model.Application;
//import com.example.job_portal.Model.Job;
//import com.example.job_portal.Model.JobSeeker;
//import com.example.job_portal.Repository.ApplicationRepository;
//import com.example.job_portal.Repository.JobRepository;
//import com.example.job_portal.Repository.JobSeekerRepository;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//public class ApplicationService {
//
//    private final ApplicationRepository applicationRepository;
//    private final JobRepository jobRepository;
//    private final JobSeekerRepository jobSeekerRepository;
//
//    public ApplicationService(ApplicationRepository applicationRepository,
//                              JobRepository jobRepository,
//                              JobSeekerRepository jobSeekerRepository) {
//        this.applicationRepository = applicationRepository;
//        this.jobRepository = jobRepository;
//        this.jobSeekerRepository = jobSeekerRepository;
//    }
//
//    public List<Application> getApplicationsBySeeker(Long jobSeekerId) {
//        JobSeeker seeker = jobSeekerRepository.findById(jobSeekerId)
//                .orElseThrow(() -> new RuntimeException("Seeker not found"));
//        return applicationRepository.findBySeeker(jobSeekerId);
//    }
//
//    public Application applyForJob(Long jobId, Long jobSeekerId) {
//        Job job = jobRepository.findById(jobId)
//                .orElseThrow(() -> new RuntimeException("Job not found"));
//        JobSeeker seeker = jobSeekerRepository.findById(jobSeekerId)
//                .orElseThrow(() -> new RuntimeException("Seeker not found"));
//
//        Application application = Application.builder()
//                .job(job)
//                .seeker(seeker)
//                .status("Pending")
//                .appliedAt(LocalDateTime.now())
//                .build();
//
//        return applicationRepository.save(application);
//    }
//
//    public void withdrawApplication(Long applicationId) {
//        if (!applicationRepository.existsById(Math.toIntExact(applicationId))) {
//            throw new RuntimeException("Application not found");
//        }
//        applicationRepository.deleteById(Math.toIntExact(applicationId));
//    }
//}


package com.example.job_portal.Service;

import com.example.job_portal.Model.Application;
import com.example.job_portal.Model.Job;
import com.example.job_portal.Model.JobSeeker;
import com.example.job_portal.Repository.ApplicationRepository;
import com.example.job_portal.Repository.JobRepository;
import com.example.job_portal.Repository.JobSeekerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final JobSeekerRepository jobSeekerRepository;

    public ApplicationService(ApplicationRepository applicationRepository,
                              JobRepository jobRepository,
                              JobSeekerRepository jobSeekerRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.jobSeekerRepository = jobSeekerRepository;
    }

    public List<Application> getApplicationsBySeeker(Long jobSeekerId) {
        JobSeeker seeker = jobSeekerRepository.findById(jobSeekerId)
                .orElseThrow(() -> new RuntimeException("Seeker not found"));
        return applicationRepository.findBySeeker(seeker);
    }

    public Application applyForJob(Long jobId, Long jobSeekerId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        JobSeeker seeker = jobSeekerRepository.findById(jobSeekerId)
                .orElseThrow(() -> new RuntimeException("Seeker not found"));

        Application application = Application.builder()
                .job(job)
                .seeker(seeker)
                .status("Pending")
                .appliedAt(LocalDateTime.now())
                .build();

        return applicationRepository.save(application);
    }


    //added now
    public Application applyForJobPost(Application applicationRequest) {
        Long jobId = Long.valueOf(applicationRequest.getJob().getJobId());
        Long seekerId = Long.valueOf(applicationRequest.getSeeker().getSeekerId());

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        JobSeeker seeker = jobSeekerRepository.findById(seekerId)
                .orElseThrow(() -> new RuntimeException("Seeker not found"));

        Application application = Application.builder()
                .job(job)
                .seeker(seeker)
                .status(applicationRequest.getStatus() != null ? applicationRequest.getStatus() : "Pending")
                .appliedAt(LocalDateTime.now())
                .shortlistedAt(applicationRequest.getShortlistedAt())
                .hiredAt(applicationRequest.getHiredAt())
                .rejectedAt(applicationRequest.getRejectedAt())
                .build();

        return applicationRepository.save(application);
    }

    public void withdrawApplication(Long applicationId) {
        if (!applicationRepository.existsById(applicationId)) {
            throw new RuntimeException("Application not found");
        }
        applicationRepository.deleteById(applicationId);
    }

    public List<Application> applicationBasedOnJobid(int jobid) {
        return applicationRepository.findByJobJobId(jobid);
    }
}

