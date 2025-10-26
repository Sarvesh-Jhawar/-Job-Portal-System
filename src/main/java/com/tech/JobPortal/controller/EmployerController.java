package com.tech.JobPortal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tech.JobPortal.entity.Job;
import com.tech.JobPortal.entity.User;
import com.tech.JobPortal.service.JobService;
import com.tech.JobPortal.service.UserService;

@Controller
@RequestMapping("/employer")
public class EmployerController {

    @Autowired
    private JobService jobService;

    @Autowired
    private UserService userService; // Needed to fetch logged-in user

    // ✅ Employer dashboard
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        User employer = getLoggedInUser();
        List<Job> jobs = jobService.getJobsByEmployer(employer);
        model.addAttribute("jobs", jobs);
        return "employer-dashboard";
    }

    // ✅ Show post-job form
    @GetMapping("/post-job")
    public String showJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "post-job";
    }

    // ✅ Post new job
    @PostMapping("/post-job")
    public String postJob(@ModelAttribute Job job) {
        User employer = getLoggedInUser();
        job.setPostedBy(employer);
        jobService.postJob(job);
        return "redirect:/employer/my-jobs";
    }

    // ✅ View jobs posted by employer
    @GetMapping("/my-jobs")
    public String viewMyJobs(Model model) {
        User employer = getLoggedInUser();
        List<Job> jobs = jobService.getJobsByEmployer(employer);
        model.addAttribute("jobs", jobs);
        return "my-jobs";
    }

    // Utility method to get the currently logged-in user
    private User getLoggedInUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName(); // username is stored in Spring Security
        return userService.findByEmail(username); // Use findByEmail since Spring Security uses email
    }
}