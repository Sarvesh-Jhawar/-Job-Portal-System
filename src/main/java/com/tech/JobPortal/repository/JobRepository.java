package com.tech.JobPortal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tech.JobPortal.entity.Job;
import com.tech.JobPortal.entity.User;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    // ✅ Find all jobs posted by a specific employer
    List<Job> findByPostedBy(User postedBy);

    // ✅ Search jobs by title or location (case-insensitive)
    List<Job> findByTitleContainingIgnoreCaseOrLocationContainingIgnoreCase(String title, String location);
}
