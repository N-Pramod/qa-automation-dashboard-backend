package com.pramod.qa_dashboard_backend.testcases.automation.entity;

import jakarta.persistence.*;

@Entity
public class AutomationTestCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String className;
    private String methodName;

    @Column(length = 5000)
    private String code;

    private Long requirementId;

    // Getters & Setters
    public Long getId() { return id; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getMethodName() { return methodName; }
    public void setMethodName(String methodName) { this.methodName = methodName; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public Long getRequirementId() { return requirementId; }
    public void setRequirementId(Long requirementId) { this.requirementId = requirementId; }
}
