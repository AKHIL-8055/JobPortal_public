package com.example.job_portal.Controller;


import com.example.job_portal.Model.JobSeeker;
import com.example.job_portal.Service.JobSeekerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobSeekers")
public class JobSeekerController {

    private final JobSeekerService jobSeekerService;

    public JobSeekerController(JobSeekerService jobSeekerService) {
        this.jobSeekerService = jobSeekerService;
    }


    @GetMapping("/allJobSeekers")
    public List<JobSeeker> getAllJobSeekers() {
        return jobSeekerService.getAllJobSeekers();
    }

    @GetMapping("/allJobSeekers/{id}")
    public JobSeeker getJobSeekerById(@PathVariable Long id) {
        return jobSeekerService.getJobSeekerById(id)
                .orElseThrow(() -> new RuntimeException("Job Seeker not found"));
    }

    @PutMapping("/updateJobSeeker/{id}")
    public JobSeeker updateJobSeeker(@PathVariable Long id, @RequestBody JobSeeker jobSeeker) {
        return jobSeekerService.updateJobSeeker(id, jobSeeker);
    }

    @DeleteMapping("/deleteJobSeeker/{id}")
    public void deleteJobSeeker(@PathVariable Long id) {
        jobSeekerService.deleteJobSeeker(id);
    }
}
