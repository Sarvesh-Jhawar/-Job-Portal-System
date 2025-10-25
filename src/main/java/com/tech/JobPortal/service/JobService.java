package com.tech.JobPortal.service;

import com.tech.JobPortal.entity.Job;
import com.tech.JobPortal.entity.User;
import java.util.List;

public interface JobService {
    Job postJob(Job job);
    List<Job> getAllJobs();
    List<Job> getJobsByEmployer(User employer);
    List<Job> searchJobs(String keyword);
    Job getJobById(Long id);
}
