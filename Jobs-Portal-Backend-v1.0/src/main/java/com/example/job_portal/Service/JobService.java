package com.example.job_portal.Service;


import com.example.job_portal.Model.Job;
import com.example.job_portal.Model.JobProvider;
import com.example.job_portal.Repository.JobProviderRepository;
import com.example.job_portal.Repository.JobRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JobService {
    private final JobRepository jobRepository;
    private final JobProviderRepository jobProviderRepository;

    public JobService(JobRepository jobRepository, JobProviderRepository jobProviderRepository) {
        this.jobRepository = jobRepository;
        this.jobProviderRepository = jobProviderRepository;
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public List<Job> getAllJobsByProvider(Long providerId) {
        return jobRepository.findByProviderProviderId(providerId);
    }

    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);
    }

    public Job createJob(Job job, Long providerId) {
        JobProvider provider = jobProviderRepository.findById(providerId)
                .orElseThrow(() -> new RuntimeException("Provider not found with id: " + providerId));

        job.setProvider(provider);
        job.setPostedAt(LocalDateTime.now());

        return jobRepository.save(job);
    }

    public Job updateJob(Long jobId, Long providerId, Job updated) {
        JobProvider provider = jobProviderRepository.findById(providerId)
                .orElseThrow(() -> new RuntimeException("Provider not found with id: " + providerId));

        return jobRepository.findById(jobId)
                .map(existing -> {
                    if (!existing.getProvider().getProviderId().equals(provider.getProviderId())) {
                        throw new RuntimeException("You are not allowed to update this job");
                    }

                    existing.setTitle(updated.getTitle());
                    existing.setDescription(updated.getDescription());
                    existing.setLocation(updated.getLocation());
                    existing.setPincode(updated.getPincode());
                    existing.setSalaryMin(updated.getSalaryMin());
                    existing.setSalaryMax(updated.getSalaryMax());
                    existing.setSalaryType(updated.getSalaryType());
                    existing.setSkillsRequired(updated.getSkillsRequired());
                    existing.setExperienceRequired(updated.getExperienceRequired());
                    existing.setWorkType(updated.getWorkType());
                    existing.setJobCategory(updated.getJobCategory());
                    existing.setOpenings(updated.getOpenings());
                    existing.setBenefits(updated.getBenefits());
                    existing.setExpiresAt(updated.getExpiresAt());

                    return jobRepository.save(existing);
                }).orElseThrow(() -> new RuntimeException("Job not found"));
    }

    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }

    public List<Job> searchJobs(String query) {
        return jobRepository.searchJobsByAllFields(query);
    }

    public List<Job> filterJobs(
            String location,
            Integer experienceRequired,
            String jobCategory,
            String workType,
            Double salaryMin,
            LocalDateTime postedAfter
    ) {
        return jobRepository.filterJobs(location, experienceRequired, jobCategory, workType, salaryMin, postedAfter);
    }

}
