package com.pramod.qa_dashboard_backend.ai.vision.dto;

import java.util.List;

public class ScreenshotAnalysis {

    private String screenName;
    private String summary;
    private List<String> uiElements;
    private List<String> userActions;
    private List<String> testScenarios;

    public ScreenshotAnalysis() {
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public List<String> getUiElements() {
        return uiElements;
    }

    public void setUiElements(List<String> uiElements) {
        this.uiElements = uiElements;
    }

    public List<String> getUserActions() {
        return userActions;
    }

    public void setUserActions(List<String> userActions) {
        this.userActions = userActions;
    }

    public List<String> getTestScenarios() {
        return testScenarios;
    }

    public void setTestScenarios(List<String> testScenarios) {
        this.testScenarios = testScenarios;
    }
}