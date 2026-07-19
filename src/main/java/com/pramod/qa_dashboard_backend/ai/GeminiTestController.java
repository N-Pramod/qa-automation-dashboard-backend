package com.pramod.qa_dashboard_backend.ai;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pramod.qa_dashboard_backend.ai.vision.GeminiVisionService;

@RestController
@RequestMapping("/api/gemini")
public class GeminiTestController {

    private final GeminiVisionService geminiVisionService;

    public GeminiTestController(GeminiVisionService geminiVisionService) {
        this.geminiVisionService = geminiVisionService;
    }

    @GetMapping("/test")
    public String testGemini() {
        return geminiVisionService.testConnection();
    }
}