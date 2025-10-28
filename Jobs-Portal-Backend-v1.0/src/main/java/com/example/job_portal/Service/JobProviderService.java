package com.example.job_portal.Service;

import com.example.job_portal.Model.Application;
import com.example.job_portal.Model.JobProvider;
import com.example.job_portal.Repository.ApplicationRepository;
import com.example.job_portal.Repository.JobProviderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobProviderService {
    private final JobProviderRepository jobProviderRepository;
    private final ApplicationRepository applicationRepository;

    public JobProviderService(JobProviderRepository jobProviderRepository, ApplicationRepository applicationRepository) {
        this.jobProviderRepository = jobProviderRepository;
        this.applicationRepository = applicationRepository;
    }

    public List<JobProvider> getAllProviders() {
        return jobProviderRepository.findAll();
    }

    public Optional<JobProvider> getProviderById(Long id) {
        return jobProviderRepository.findById(id);
    }


    public JobProvider updateProvider(Long id, JobProvider updated) {
        return jobProviderRepository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setAadhaarNumber(updated.getAadhaarNumber());
                    existing.setPhoneNumber(updated.getPhoneNumber());
                    existing.setEmail(updated.getEmail());
                    existing.setPasswordHash(updated.getPasswordHash());
                    existing.setOrganizationName(updated.getOrganizationName());
                    existing.setAddress(updated.getAddress());
                    existing.setPincode(updated.getPincode());
                    existing.setBusinessType(updated.getBusinessType());
                    existing.setGstNumber(updated.getGstNumber());
                    existing.setProfilePhotoUrl(updated.getProfilePhotoUrl());
                    return jobProviderRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Job Provider not found"));
    }

    public void deleteProvider(Long id) {
        jobProviderRepository.deleteById(id);
    }

    public List<Application> AppliedJobSeekers(Long jobProviderId) {
        JobProvider provider = jobProviderRepository.findById(jobProviderId)
                .orElseThrow(() -> new RuntimeException("Provider not found"));
        return applicationRepository.findByJob_Provider(provider);
    }

}
