package com.pramod.qa_dashboard_backend.ai.apitestcase;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pramod.qa_dashboard_backend.dto.api.ApiTestCaseRequest;
import com.pramod.qa_dashboard_backend.dto.api.ApiTestCaseResponse;

@RestController
@RequestMapping("/api/api-testcases")
@CrossOrigin(origins = "*")
public class ApiTestCaseController {

    private final ApiTestCaseGenerationService service;

    public ApiTestCaseController(ApiTestCaseGenerationService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public ResponseEntity<ApiTestCaseResponse> generateApiTestCases(
            @RequestBody ApiTestCaseRequest request)
            throws Exception {

        ApiTestCaseResponse response =
                service.generateApiTestCases(
                        request.getRequirement());

        return ResponseEntity.ok(response);
    }
}