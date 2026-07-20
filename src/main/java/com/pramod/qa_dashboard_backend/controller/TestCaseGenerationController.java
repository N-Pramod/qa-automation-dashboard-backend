package com.pramod.qa_dashboard_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pramod.qa_dashboard_backend.ai.testcase.TestCaseGenerationService;
import com.pramod.qa_dashboard_backend.ai.testcase.dto.ManualTestCaseResponse;
import com.pramod.qa_dashboard_backend.ai.testcase.dto.TestCaseRequest;

@RestController
@RequestMapping("/api/testcases")
@CrossOrigin(origins = "*")
public class TestCaseGenerationController {

    private final TestCaseGenerationService service;

    public TestCaseGenerationController(TestCaseGenerationService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public ResponseEntity<ManualTestCaseResponse> generate(
            @RequestBody TestCaseRequest request) throws Exception {

        ManualTestCaseResponse response =
                service.generateManualTestCases(
                        request.getRequirement());

        return ResponseEntity.ok(response);
    }
}