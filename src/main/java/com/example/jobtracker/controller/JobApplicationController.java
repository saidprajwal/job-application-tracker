package com.example.jobtracker.controller;

import com.example.jobtracker.entity.JobApplication;
import com.example.jobtracker.service.JobApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public JobApplication createJob(@RequestBody JobApplication job) {
        return service.save(job);
    }

    @GetMapping
    public List<JobApplication> getAllJobs() {
        return service.getAll();
    }
}