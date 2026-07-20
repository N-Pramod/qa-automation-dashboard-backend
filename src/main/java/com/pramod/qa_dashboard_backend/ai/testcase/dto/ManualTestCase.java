package com.pramod.qa_dashboard_backend.ai.testcase.dto;

import java.util.List;

public class ManualTestCase {

    private String testId;
    private String scenario;
    private List<String> steps;
    private String expectedResult;
    private String priority;

    public ManualTestCase() {
    }

    public ManualTestCase(String testId,
                          String scenario,
                          List<String> steps,
                          String expectedResult,
                          String priority) {
        this.testId = testId;
        this.scenario = scenario;
        this.steps = steps;
        this.expectedResult = expectedResult;
        this.priority = priority;
    }

    public String getTestId() {
        return testId;
    }

    public void setTestId(String testId) {
        this.testId = testId;
    }

    public String getScenario() {
        return scenario;
    }

    public void setScenario(String scenario) {
        this.scenario = scenario;
    }

    public List<String> getSteps() {
        return steps;
    }

    public void setSteps(List<String> steps) {
        this.steps = steps;
    }

    public String getExpectedResult() {
        return expectedResult;
    }

    public void setExpectedResult(String expectedResult) {
        this.expectedResult = expectedResult;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}