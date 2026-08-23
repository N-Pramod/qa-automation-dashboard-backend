package com.pramod.qa_dashboard_backend.ai.selenium;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.pramod.qa_dashboard_backend.dto.selenium.SeleniumRequest;
import com.pramod.qa_dashboard_backend.dto.selenium.SeleniumResponse;

@Service
public class SeleniumGenerationService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model}")
    private String model;

    private Client getClient() {
        return Client.builder()
                .apiKey(apiKey)
                .build();
    }

    public SeleniumResponse generateCode(SeleniumRequest request)
            throws Exception {

        String prompt = """
You are a Senior QA Automation Engineer.

Generate production-quality Java Selenium automation code using:

- Java
- Selenium WebDriver
- TestNG

Rules:

1. Return ONLY Java code.
2. Do not include markdown.
3. Do not include explanations.
4. Use Page Object Model style where appropriate.
5. Add proper imports.
6. Create a class named SeleniumAutomationTest.
7. Use @Test annotation.
8. Include WebDriver setup.
9. Add assertions for the expected result.

Scenario:
%s

Pre-condition:
%s

Test Steps:
%s

Expected Result:
%s
"""
.formatted(
        request.getScenario(),
        request.getPreCondition(),
        request.getTestSteps(),
        request.getExpectedResult()
);

        Client client = getClient();

        GenerateContentResponse response =
                client.models.generateContent(
                        model,
                        prompt,
                        null);

        return new SeleniumResponse(response.text());
    }
}