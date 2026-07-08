package com.pramod.qa_dashboard_backend.screenshotai.entity;

public class GeneratedTestCase {

    private String testType;
    private String title;
    private String priority;
    private String steps;
    private String expectedResult;

    public GeneratedTestCase() {
    }

    public GeneratedTestCase(String testType,
                             String title,
                             String priority,
                             String steps,
                             String expectedResult) {
        this.testType = testType;
        this.title = title;
        this.priority = priority;
        this.steps = steps;
        this.expectedResult = expectedResult;
    }

    public String getTestType() {
        return testType;
    }

    public void setTestType(String testType) {
        this.testType = testType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getSteps() {
        return steps;
    }

    public void setSteps(String steps) {
        this.steps = steps;
    }

    public String getExpectedResult() {
        return expectedResult;
    }

    public void setExpectedResult(String expectedResult) {
        this.expectedResult = expectedResult;
    }
}