package com.tech.JobPortal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tech.JobPortal.entity.Job;
import com.tech.JobPortal.entity.User;
import com.tech.JobPortal.service.JobService;

@Controller
@RequestMapping("/employer")
public class EmployerController {

    @Autowired
    private JobService jobService;

    // ✅ Employer dashboard
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        return "employer-dashboard";
    }

    // ✅ Post new job
    @GetMapping("/post-job")
    public String showJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "post-job";
    }

    @PostMapping("/post-job")
    public String postJob(@ModelAttribute Job job, Model model) {
        // TODO: Get logged-in employer from session
        User employer = new User();
        employer.setId(1L); // temporary
        job.setPostedBy(employer);

        jobService.postJob(job);
        model.addAttribute("success", "Job posted successfully!");
        return "redirect:/employer/my-jobs";
    }

    // ✅ View jobs posted by employer
    @GetMapping("/my-jobs")
    public String viewMyJobs(Model model) {
        User employer = new User();
        employer.setId(1L); // temporary
        List<Job> jobs = jobService.getJobsByEmployer(employer);
        model.addAttribute("jobs", jobs);
        return "my-jobs";
    }
}