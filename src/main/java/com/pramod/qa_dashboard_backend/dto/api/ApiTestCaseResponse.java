package com.pramod.qa_dashboard_backend.dto.api;

import java.util.List;

public class ApiTestCaseResponse {

    private List<ApiTestCase> testCases;

    public ApiTestCaseResponse() {
    }

    public List<ApiTestCase> getTestCases() {
        return testCases;
    }

    public void setTestCases(List<ApiTestCase> testCases) {
        this.testCases = testCases;
    }
}