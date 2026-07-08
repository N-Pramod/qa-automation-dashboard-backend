package com.pramod.qa_dashboard_backend.screenshotai.ai;

import org.springframework.stereotype.Service;

import com.pramod.qa_dashboard_backend.ai.GroqAIService;
import com.pramod.qa_dashboard_backend.screenshotai.dto.ScreenshotAnalysisResponse;

@Service
public class ScreenshotAIEngine {

    private final GroqAIService groqAIService;

    public ScreenshotAIEngine(GroqAIService groqAIService) {
        this.groqAIService = groqAIService;
    }

    public ScreenshotAnalysisResponse analyzeScreenshot(String screenshotDescription) {

        ScreenshotAnalysisResponse response = new ScreenshotAnalysisResponse();

        response.setScreenName("AI Analysis Pending");

        return response;
    }

}