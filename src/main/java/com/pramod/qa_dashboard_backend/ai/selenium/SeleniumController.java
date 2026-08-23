package com.pramod.qa_dashboard_backend.ai.selenium;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pramod.qa_dashboard_backend.dto.selenium.SeleniumRequest;
import com.pramod.qa_dashboard_backend.dto.selenium.SeleniumResponse;

@RestController
@RequestMapping("/api/selenium")
@CrossOrigin(origins = "*")
public class SeleniumController {

    private final SeleniumGenerationService service;

    public SeleniumController(SeleniumGenerationService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public ResponseEntity<SeleniumResponse> generateCode(
            @RequestBody SeleniumRequest request)
            throws Exception {

        SeleniumResponse response = service.generateCode(request);

        return ResponseEntity.ok(response);
    }
}