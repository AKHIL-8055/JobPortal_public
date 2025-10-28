package com.example.job_portal.Service;


import com.example.job_portal.Model.JobSeeker;
import com.example.job_portal.Repository.JobSeekerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobSeekerService {
    private final JobSeekerRepository jobSeekerRepository;

    public JobSeekerService(JobSeekerRepository jobSeekerRepository) {
        this.jobSeekerRepository = jobSeekerRepository;
    }

    public List<JobSeeker> getAllJobSeekers() {
        return jobSeekerRepository.findAll();
    }

    public Optional<JobSeeker> getJobSeekerById(Long id) {
        return jobSeekerRepository.findById(id);
    }



    public JobSeeker updateJobSeeker(Long id, JobSeeker updated) {
        return jobSeekerRepository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setAadhaarNumber(updated.getAadhaarNumber());
                    existing.setPhoneNumber(updated.getPhoneNumber());
                    existing.setEmail(updated.getEmail());
                    existing.setPasswordHash(updated.getPasswordHash());
                    existing.setAddress(updated.getAddress());
                    existing.setExperience(updated.getExperience());
                    existing.setPincode(updated.getPincode());
                    existing.setDateOfBirth(updated.getDateOfBirth());
                    existing.setGender(updated.getGender());
                    existing.setSkills(updated.getSkills());
                    existing.setExperienceYears(updated.getExperienceYears());
                    existing.setLanguages(updated.getLanguages());
                    existing.setProfilePhotoUrl(updated.getProfilePhotoUrl());
                    existing.setBio(updated.getBio());
                    return jobSeekerRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Job Seeker not found"));
    }

    public void deleteJobSeeker(Long id) {
        jobSeekerRepository.deleteById(id);
    }
}
