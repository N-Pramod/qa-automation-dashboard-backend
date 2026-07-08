package com.pramod.qa_dashboard_backend.controller;

import com.pramod.qa_dashboard_backend.entity.TestExecution;
import com.pramod.qa_dashboard_backend.parser.TestNgReportParser;
import com.pramod.qa_dashboard_backend.parser.TestNgResult;
import com.pramod.qa_dashboard_backend.repository.TestExecutionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.io.File;
import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;




import java.time.LocalDateTime;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/executions")
public class TestExecutionController {

    private final TestExecutionRepository repository;

    public TestExecutionController(TestExecutionRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public TestExecution saveExecution(@RequestBody TestExecution execution) {

        execution.setExecutionTime(LocalDateTime.now());

        // Business logic
        if (execution.getFailedTests() > 0) {
            execution.setStatus("FAIL");
        } else {
            execution.setStatus("PASS");
        }

        return repository.save(execution);
    }


    @GetMapping
    public List<TestExecution> getAllExecutions() {
        return repository.findAll();
    }
    
    @GetMapping("/summary")
    public Map<String, Object> getSummary() {

        List<TestExecution> executions = repository.findAll();

        int totalRuns = executions.size();
        long passedRuns = executions.stream()
                .filter(e -> "PASS".equals(e.getStatus()))
                .count();

        long failedRuns = totalRuns - passedRuns;

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalRuns", totalRuns);
        summary.put("passedRuns", passedRuns);
        summary.put("failedRuns", failedRuns);

        return summary;
    }
    
    @Autowired
    private TestNgReportParser testNgReportParser;

    @PostMapping("/report")
    public ResponseEntity<String> uploadTestNgReport(
            @RequestParam("file") MultipartFile file,
            @RequestParam("projectName") String projectName,
            @RequestParam("testType") String testType) {

        try {
            File tempFile = File.createTempFile("testng-results", ".xml");
            file.transferTo(tempFile);

            TestNgResult result = testNgReportParser.parse(tempFile);

            TestExecution execution = new TestExecution();
            execution.setProjectName(projectName);
            execution.setTestType(testType);
            execution.setTotalTests(result.getTotal());
            execution.setPassedTests(result.getPassed());
            execution.setFailedTests(result.getFailed());
            execution.setStatus(result.getFailed() > 0 ? "FAIL" : "PASS");
            execution.setExecutionTime(LocalDateTime.now());

            repository.save(execution);

            return ResponseEntity.ok("Report uploaded and processed successfully");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Failed to process report");
        }
    }

    @GetMapping("/analytics/pass-percentage")
    public Map<String, Object> getPassPercentage() {

        List<TestExecution> executions = repository.findAll();

        int totalRuns = executions.size();
        long passedRuns = executions.stream()
                .filter(e -> "PASS".equals(e.getStatus()))
                .count();

        long failedRuns = totalRuns - passedRuns;

        double passPercentage = totalRuns == 0
                ? 0
                : (passedRuns * 100.0) / totalRuns;

        Map<String, Object> response = new HashMap<>();
        response.put("totalRuns", totalRuns);
        response.put("passedRuns", passedRuns);
        response.put("failedRuns", failedRuns);
        response.put("passPercentage", passPercentage);

        return response;
    }
    
    @GetMapping("/analytics/trend")
    public List<Map<String, Object>> getExecutionTrend() {

        List<TestExecution> executions = repository.findAll();

        return executions.stream()
                .sorted((a, b) -> a.getExecutionTime().compareTo(b.getExecutionTime()))
                .map(e -> {
                    Map<String, Object> data = new HashMap<>();
                    data.put("executionTime", e.getExecutionTime());
                    data.put("status", e.getStatus());
                    data.put("passedTests", e.getPassedTests());
                    data.put("failedTests", e.getFailedTests());
                    return data;
                })
                .toList();
    }

    @GetMapping("/analytics/failure-frequency")
    public Map<String, Object> getFailureFrequency() {

        List<TestExecution> executions = repository.findAll();

        long totalRuns = executions.size();
        long failedRuns = executions.stream()
                .filter(e -> "FAIL".equals(e.getStatus()))
                .count();

        long passedRuns = totalRuns - failedRuns;

        double failureRate = totalRuns == 0
                ? 0
                : (failedRuns * 100.0) / totalRuns;

        Map<String, Object> response = new HashMap<>();
        response.put("totalRuns", totalRuns);
        response.put("failedRuns", failedRuns);
        response.put("passedRuns", passedRuns);
        response.put("failureRate", failureRate);

        return response;
    }

    @GetMapping("/analytics/project-wise")
    public List<Map<String, Object>> getProjectWiseAnalytics() {

        List<TestExecution> executions = repository.findAll();

        Map<String, List<TestExecution>> groupedByProject =
                executions.stream()
                        .collect(Collectors.groupingBy(TestExecution::getProjectName));

        List<Map<String, Object>> response = new ArrayList<>();

        for (Map.Entry<String, List<TestExecution>> entry : groupedByProject.entrySet()) {

            String projectName = entry.getKey();
            List<TestExecution> projectExecutions = entry.getValue();

            int totalRuns = projectExecutions.size();
            long passedRuns = projectExecutions.stream()
                    .filter(e -> "PASS".equals(e.getStatus()))
                    .count();
            long failedRuns = totalRuns - passedRuns;

            double passPercentage = totalRuns == 0
                    ? 0
                    : (passedRuns * 100.0) / totalRuns;

            Map<String, Object> data = new HashMap<>();
            data.put("projectName", projectName);
            data.put("totalRuns", totalRuns);
            data.put("passedRuns", passedRuns);
            data.put("failedRuns", failedRuns);
            data.put("passPercentage", passPercentage);

            response.add(data);
        }

        return response;
    }



}
