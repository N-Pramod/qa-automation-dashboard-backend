package com.pramod.qa_dashboard_backend.ai.apitestcase;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.pramod.qa_dashboard_backend.dto.api.ApiTestCaseResponse;

@Service
public class ApiTestCaseGenerationService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model}")
    private String model;

    private final ObjectMapper objectMapper;

    public ApiTestCaseGenerationService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    private Client getClient() {
        return Client.builder()
                .apiKey(apiKey)
                .build();
    }

    public ApiTestCaseResponse generateApiTestCases(String requirement)
            throws Exception {

        String prompt = """
You are a Senior API Test Engineer.

Generate professional API test cases.

Return ONLY valid JSON.

Priority must be one of:

High
Medium
Low

Do not include markdown.
Do not include explanation.
Do not wrap inside ```.

Return JSON in this format:

{
  "testCases":[
    {
      "testId":"",
      "scenario":"",
      "method":"",
      "endpoint":"",
      "requestBody":"",
      "expectedStatus":200,
      "expectedResponse":"",
      "priority":"High"
    }
  ]
}

Requirement:

%s
""".formatted(requirement);

        Client client = getClient();

        GenerateContentResponse response =
                client.models.generateContent(
                        model,
                        prompt,
                        null);

        String json = response.text();

        System.out.println("===== API TEST CASE JSON =====");
        System.out.println(json);
        System.out.println("==============================");

        return objectMapper.readValue(
                json,
                ApiTestCaseResponse.class);
    }
}