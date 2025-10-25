package com.tech.JobPortal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tech.JobPortal.entity.Job;
import com.tech.JobPortal.entity.User;
import com.tech.JobPortal.repository.JobRepository;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepo;

    @Override
    public Job postJob(Job job) {
        return jobRepo.save(job); // Save the job to DB
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }

    @Override
    public List<Job> getJobsByEmployer(User employer) {
        return jobRepo.findByPostedBy(employer);
    }

    @Override
    public List<Job> searchJobs(String keyword) {
        return jobRepo.findByTitleContainingIgnoreCaseOrLocationContainingIgnoreCase(keyword, keyword);
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepo.findById(id).orElse(null);
    }

}
