package com.pramod.qa_dashboard_backend.ai.testcase.dto;

public class TestCaseRequest {

    private String requirement;

    public TestCaseRequest() {
    }

    public TestCaseRequest(String requirement) {
        this.requirement = requirement;
    }

    public String getRequirement() {
        return requirement;
    }

    public void setRequirement(String requirement) {
        this.requirement = requirement;
    }
}