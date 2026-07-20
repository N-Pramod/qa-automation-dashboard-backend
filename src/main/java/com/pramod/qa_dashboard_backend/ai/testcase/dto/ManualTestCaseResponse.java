package com.pramod.qa_dashboard_backend.ai.testcase.dto;

import java.util.List;

public class ManualTestCaseResponse {

    private List<ManualTestCase> testCases;

    public ManualTestCaseResponse() {
    }

    public ManualTestCaseResponse(List<ManualTestCase> testCases) {
        this.testCases = testCases;
    }

    public List<ManualTestCase> getTestCases() {
        return testCases;
    }

    public void setTestCases(List<ManualTestCase> testCases) {
        this.testCases = testCases;
    }
}