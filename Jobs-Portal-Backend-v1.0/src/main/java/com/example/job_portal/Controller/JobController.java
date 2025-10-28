package com.example.job_portal.Controller;


import com.example.job_portal.Model.Job;
import com.example.job_portal.Service.JobService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/allJobs")
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("/allJobsByProvider/{providerId}")
    public List<Job> getAllJobsByProvider(@PathVariable Long providerId) {
        return jobService.getAllJobsByProvider(providerId);
    }

    @GetMapping("/allJobs/{id}")
    public Job getJobById(@PathVariable Long id) {
        return jobService.getJobById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }

    @PostMapping("/addJob/{providerId}")
    public Job createJob(@PathVariable Long providerId, @RequestBody Job job) {
        return jobService.createJob(job, providerId);
    }

    @PutMapping("/updateJob/{jobId}/provider/{providerId}")
    public Job updateJob(@PathVariable Long jobId,
                         @PathVariable Long providerId,
                         @RequestBody Job job) {
        return jobService.updateJob(jobId, providerId, job);
    }

    @DeleteMapping("/deleteJob/{id}")
    public void deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
    }

    @GetMapping("/search")
    public List<Job> searchJobs(@RequestParam String query) {
        return jobService.searchJobs(query);
    }

    @GetMapping("/filter")
    public List<Job> filterJobs(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) Integer experienceRequired,
            @RequestParam(required = false) String jobCategory,
            @RequestParam(required = false) String workType,
            @RequestParam(required = false) Double salaryMin,
            @RequestParam(required = false) String postedAfter
    ) {
        LocalDateTime after = (postedAfter != null) ? LocalDateTime.parse(postedAfter) : null;
        return jobService.filterJobs(location, experienceRequired, jobCategory, workType, salaryMin, after);
    }

}
