package com.pramod.qa_dashboard_backend.dto.restassured;

public class RestAssuredResponse {

    private String javaCode;

    public RestAssuredResponse() {
    }

    public RestAssuredResponse(String javaCode) {
        this.javaCode = javaCode;
    }

    public String getJavaCode() {
        return javaCode;
    }

    public void setJavaCode(String javaCode) {
        this.javaCode = javaCode;
    }
}