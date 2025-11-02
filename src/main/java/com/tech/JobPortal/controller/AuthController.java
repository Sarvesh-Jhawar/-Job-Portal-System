package com.tech.JobPortal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tech.JobPortal.entity.Job;
import com.tech.JobPortal.entity.User;
import com.tech.JobPortal.service.JobService;
import com.tech.JobPortal.service.UserService;

import org.springframework.ui.Model;          // ✅ Make sure this is the correct one

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JobService jobService;

    // ✅ Home page
    @GetMapping("/")
    public String home(Model model) {
        List<Job> jobs = jobService.getAllJobs();
        model.addAttribute("jobs", jobs);
        return "index";
    }

    // ✅ Public jobs listing
    @GetMapping("/jobs")
    public String jobs(@RequestParam(required = false) String keyword, Model model) {
        List<Job> jobs;
        if (keyword != null && !keyword.trim().isEmpty()) {
            jobs = jobService.searchJobs(keyword.trim());
            model.addAttribute("keyword", keyword);
        } else {
            jobs = jobService.getAllJobs();
        }
        model.addAttribute("jobs", jobs);
        return "job-list";
    }

    // ✅ Public job details
    @GetMapping("/job/{id}")
    public String viewJob(@PathVariable Long id, Model model) {
        Job job = jobService.getJobById(id);
        if (job == null) {
            return "redirect:/jobs";
        }
        model.addAttribute("job", job);
        return "job-details";
    }

    // ✅ Show registration form
    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // ✅ Register new user
    @PostMapping("/signup")
    public String registerUser(@ModelAttribute User user, Model model) {
        if (userService.existsByEmail(user.getEmail())) {
            model.addAttribute("error", "Email already exists!");
            return "register";  // change here too
        }

        userService.saveUser(user);
        model.addAttribute("success", "Registration successful! Please log in.");
        return "login";
    }

    // ✅ Show login form
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    // ✅ Handle login
    @PostMapping("/login")
    public String loginUser(@ModelAttribute User user, Model model) {
        User existingUser = userService.findByEmailAndPassword(user.getEmail(), user.getPassword());

        if (existingUser == null) {
            model.addAttribute("error", "Invalid email or password!");
            return "login";
        }

        if (existingUser.getRole().equals("EMPLOYER")) {
            return "redirect:/employer/dashboard";
        } else {
            return "redirect:/applicant/dashboard";
        }
    }
}