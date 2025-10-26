package com.tech.JobPortal.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tech.JobPortal.entity.Application;
import com.tech.JobPortal.entity.Job;
import com.tech.JobPortal.entity.User;
import com.tech.JobPortal.repository.ApplicationRepository;
import com.tech.JobPortal.repository.JobRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository appRepo;

    @Autowired
    private JobRepository jobRepo;

    @Override
    public Application applyToJob(User user, Job job) {
        List<Application> existing = appRepo.findAll().stream()
            .filter(a -> a.getUser().getId().equals(user.getId()) &&
                         a.getJob().getId().equals(job.getId()))
            .collect(Collectors.toList());

        if (!existing.isEmpty()) {
            return existing.get(0); // already applied
        }

        Application app = new Application();
        app.setUser(user);
        app.setJob(job);
        app.setStatus("Applied");
        return appRepo.save(app);
    }

    @Override
    public List<Application> getApplicationsByUser(User user) {
        return appRepo.findAll().stream()
                .filter(a -> a.getUser().getId().equals(user.getId()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Application> getApplicationsForEmployer(User employer) {
        return appRepo.findAll().stream()
                .filter(a -> a.getJob().getPostedBy().getId().equals(employer.getId()))
                .collect(Collectors.toList());
    }

    @Override
    public Application updateApplicationStatus(Long appId, String status) {
        Application app = appRepo.findById(appId).orElse(null);
        if (app != null) {
            app.setStatus(status);
            return appRepo.save(app);
        }
        return null;
    }
}
