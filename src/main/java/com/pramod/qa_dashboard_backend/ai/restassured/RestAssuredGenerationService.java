package com.pramod.qa_dashboard_backend.ai.restassured;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.pramod.qa_dashboard_backend.dto.restassured.RestAssuredRequest;
import com.pramod.qa_dashboard_backend.dto.restassured.RestAssuredResponse;

@Service
public class RestAssuredGenerationService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model}")
    private String model;

    private Client getClient() {
        return Client.builder()
                .apiKey(apiKey)
                .build();
    }

    public RestAssuredResponse generateCode(RestAssuredRequest request)
            throws Exception {

        String prompt = """
You are a Senior QA Automation Engineer.

Generate production-quality Java automation code using:

- Rest Assured
- TestNG

Rules:

1. Return ONLY Java code.
2. Do not include markdown.
3. Do not include explanations.
4. Use given(), when(), then().
5. Add proper imports.
6. Create a class named ApiAutomationTest.
7. Use @Test annotation.
8. Validate the expected status code.

Scenario:
%s

Method:
%s

Endpoint:
%s

Request Body:
%s

Expected Status:
%d

Expected Response:
%s
"""
.formatted(
        request.getScenario(),
        request.getMethod(),
        request.getEndpoint(),
        request.getRequestBody(),
        request.getExpectedStatus(),
        request.getExpectedResponse()
);

        Client client = getClient();

        GenerateContentResponse response =
                client.models.generateContent(
                        model,
                        prompt,
                        null);

        return new RestAssuredResponse(response.text());
    }
}