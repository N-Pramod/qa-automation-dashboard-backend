package com.pramod.qa_dashboard_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "test_execution")
public class TestExecution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String status; // PASS / FAIL

    private String projectName;
    private String testType;      // UI / API / Regression
    private int totalTests;
    private int passedTests;
    private int failedTests;

    private LocalDateTime executionTime;

    // Constructors
    public TestExecution() {}

    public TestExecution(String projectName, String testType, int totalTests,
                         int passedTests, int failedTests, LocalDateTime executionTime) {
        this.projectName = projectName;
        this.testType = testType;
        this.totalTests = totalTests;
        this.passedTests = passedTests;
        this.failedTests = failedTests;
        this.executionTime = executionTime;
    }

    // Getters & Setters
    public Long getId() { return id; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public String getTestType() { return testType; }
    public void setTestType(String testType) { this.testType = testType; }

    public int getTotalTests() { return totalTests; }
    public void setTotalTests(int totalTests) { this.totalTests = totalTests; }

    public int getPassedTests() { return passedTests; }
    public void setPassedTests(int passedTests) { this.passedTests = passedTests; }

    public int getFailedTests() { return failedTests; }
    public void setFailedTests(int failedTests) { this.failedTests = failedTests; }

    public LocalDateTime getExecutionTime() { return executionTime; }
    public void setExecutionTime(LocalDateTime executionTime) { this.executionTime = executionTime; }
    
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
