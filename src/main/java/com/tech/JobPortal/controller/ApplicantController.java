package com.tech.JobPortal.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tech.JobPortal.entity.Application;
import com.tech.JobPortal.entity.Job;
import com.tech.JobPortal.entity.User;
import com.tech.JobPortal.service.ApplicationService;
import com.tech.JobPortal.service.JobService;
import com.tech.JobPortal.service.UserService;

@Controller
@RequestMapping("/applicant")
public class ApplicantController {

   @Autowired
    private JobService jobService;

    @Autowired
    private ApplicationService appService;

    @Autowired
    private UserService userService;

    // ✅ Applicant dashboard
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        List<Job> jobs = jobService.getAllJobs();
        model.addAttribute("jobs", jobs);
        return "applicant-dashboard";
    }

    // ✅ Search jobs
    @GetMapping("/search")
    public String searchJobs(@RequestParam("keyword") String keyword, Model model) {
        List<Job> jobs = jobService.searchJobs(keyword);
        model.addAttribute("jobs", jobs);
        model.addAttribute("keyword", keyword);
        return "applicant-dashboard";
    }

    // ✅ View job details
    @GetMapping("/job/{id}")
    public String viewJob(@PathVariable Long id, Model model) {
        Job job = jobService.getJobById(id);
        model.addAttribute("job", job);
        return "job-details";
    }

    // ✅ Apply for job
    @PostMapping("/apply/{id}")
    public String applyForJob(@PathVariable Long id, Principal principal, Model model) {
        // 1️⃣ Get logged-in user
        User user = userService.findByEmail(principal.getName());

        // 2️⃣ Get the job being applied for
        Job job = jobService.getJobById(id);

        // 3️⃣ Save application in DB
        appService.applyToJob(user, job);

        model.addAttribute("success", "You have successfully applied!");
        return "redirect:/applicant/dashboard";
    }

    @GetMapping("/applications")
    public String viewApplications(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName());
        List<Application> applications = appService.getApplicationsByUser(user);
        model.addAttribute("applications", applications);
        return "my-applications";
    }
}