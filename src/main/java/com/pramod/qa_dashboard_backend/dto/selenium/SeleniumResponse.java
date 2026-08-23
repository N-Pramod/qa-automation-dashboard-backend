package com.pramod.qa_dashboard_backend.dto.selenium;

public class SeleniumResponse {

    private String javaCode;

    public SeleniumResponse() {
    }

    public SeleniumResponse(String javaCode) {
        this.javaCode = javaCode;
    }

    public String getJavaCode() {
        return javaCode;
    }

    public void setJavaCode(String javaCode) {
        this.javaCode = javaCode;
    }
}