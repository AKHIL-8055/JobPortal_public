package com.example.job_portal.Controller;

import com.example.job_portal.Model.Application;
import com.example.job_portal.Service.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping("/myApplications/{jobSeekerId}")
    public List<Application> getApplicationsBySeeker(@PathVariable Long jobSeekerId) {
        return applicationService.getApplicationsBySeeker(jobSeekerId);
    }


    @PutMapping("/apply/{jobId}/jobSeeker/{jobSeekerId}")
    public Application applyForJob(@PathVariable Long jobId, @PathVariable Long jobSeekerId) {
        return applicationService.applyForJob(jobId, jobSeekerId);
    }

    //added now
    @PostMapping("/apply")
    public Application applyForJobPost(@RequestBody Application applicationRequest) {
        return applicationService.applyForJobPost(applicationRequest);
    }

    @GetMapping("/applicationBasedOnJobid/{jobid}")   //application table lo i want based on jobid,seekerids
    public List<Application> applicationBasedOnJobid(@PathVariable int jobid){
        return applicationService.applicationBasedOnJobid(jobid);
    }




    @DeleteMapping("/{applicationId}")
    public void withdrawApplication(@PathVariable Long applicationId) {
        applicationService.withdrawApplication(applicationId);
    }
}
