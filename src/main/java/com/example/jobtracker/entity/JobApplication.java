package com.example.jobtracker.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String jobRole;
    private String status;
    private LocalDate appliedDate;

    // Constructors
    public JobApplication() {}

    public JobApplication(String companyName, String jobRole, String status, LocalDate appliedDate) {
        this.companyName = companyName;
        this.jobRole = jobRole;
        this.status = status;
        this.appliedDate = appliedDate;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public String getCompanyName() { return companyName; }
    public String getJobRole() { return jobRole; }
    public String getStatus() { return status; }
    public LocalDate getAppliedDate() { return appliedDate; }

    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }
    public void setStatus(String status) { this.status = status; }
    public void setAppliedDate(LocalDate appliedDate) { this.appliedDate = appliedDate; }
}
