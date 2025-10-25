package com.tech.JobPortal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tech.JobPortal.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> { }

