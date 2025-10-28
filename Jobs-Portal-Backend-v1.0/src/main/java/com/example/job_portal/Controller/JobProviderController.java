package com.example.job_portal.Controller;


import com.example.job_portal.Model.Application;
import com.example.job_portal.Model.JobProvider;
import com.example.job_portal.Service.JobProviderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jobProviders")
public class JobProviderController {

    private final JobProviderService jobProviderService;

    public JobProviderController(JobProviderService jobProviderService) {
        this.jobProviderService = jobProviderService;
    }

    @GetMapping("/allProviders")
    public List<JobProvider> getAllProviders() {
        return jobProviderService.getAllProviders();
    }

    //get all the jobSeeker who applied -> select * from Application where jobProviderid;
    @GetMapping("/AppliedJobSeekers/{jobProviderId}")
    public List<Application> AppliedJobSeekers(@PathVariable Long jobProviderId){
        return jobProviderService.AppliedJobSeekers(jobProviderId);
    }

    @GetMapping("/allProviders/{id}")
    public JobProvider getProviderById(@PathVariable Long id) {
        return jobProviderService.getProviderById(id)
                .orElseThrow(() -> new RuntimeException("Provider not found"));
    }

    @PutMapping("/updateProvider/{id}")
    public JobProvider updateProvider(@PathVariable Long id, @RequestBody JobProvider provider) {
        return jobProviderService.updateProvider(id, provider);
    }

    @DeleteMapping("/DeleteProvider/{id}")
    public void deleteProvider(@PathVariable Long id) {
        jobProviderService.deleteProvider(id);
    }
}
