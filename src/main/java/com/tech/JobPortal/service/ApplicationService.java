package com.tech.JobPortal.service;

import java.util.List;

import com.tech.JobPortal.entity.Application;
import com.tech.JobPortal.entity.Job;
import com.tech.JobPortal.entity.User;

public interface ApplicationService {
    Application applyToJob(User user, Job job);
    List<Application> getApplicationsByUser(User user);
    List<Application> getApplicationsForEmployer(User employer);
    Application updateApplicationStatus(Long appId, String status);
}
