package com.pramod.qa_dashboard_backend.ai.restassured;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pramod.qa_dashboard_backend.dto.restassured.RestAssuredRequest;
import com.pramod.qa_dashboard_backend.dto.restassured.RestAssuredResponse;

@RestController
@RequestMapping("/api/restassured")
@CrossOrigin(origins = "*")
public class RestAssuredController {

    private final RestAssuredGenerationService service;

    public RestAssuredController(RestAssuredGenerationService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public ResponseEntity<RestAssuredResponse> generateCode(
            @RequestBody RestAssuredRequest request)
            throws Exception {

        RestAssuredResponse response = service.generateCode(request);

        return ResponseEntity.ok(response);
    }
}