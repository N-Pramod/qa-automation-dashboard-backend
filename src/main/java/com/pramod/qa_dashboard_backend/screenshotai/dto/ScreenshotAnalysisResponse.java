package com.pramod.qa_dashboard_backend.screenshotai.dto;

import java.util.List;

import com.pramod.qa_dashboard_backend.screenshotai.entity.GeneratedTestCase;

public class ScreenshotAnalysisResponse {

    private String screenName;

    private List<String> detectedElements;

    private List<GeneratedTestCase> manualTestCases;

    private List<GeneratedTestCase> automationTestCases;

    public ScreenshotAnalysisResponse() {
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public List<String> getDetectedElements() {
        return detectedElements;
    }

    public void setDetectedElements(List<String> detectedElements) {
        this.detectedElements = detectedElements;
    }

    public List<GeneratedTestCase> getManualTestCases() {
        return manualTestCases;
    }

    public void setManualTestCases(List<GeneratedTestCase> manualTestCases) {
        this.manualTestCases = manualTestCases;
    }

    public List<GeneratedTestCase> getAutomationTestCases() {
        return automationTestCases;
    }

    public void setAutomationTestCases(List<GeneratedTestCase> automationTestCases) {
        this.automationTestCases = automationTestCases;
    }
}