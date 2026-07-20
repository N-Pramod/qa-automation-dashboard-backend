package com.pramod.qa_dashboard_backend.ai.testcase;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.pramod.qa_dashboard_backend.ai.testcase.dto.ManualTestCaseResponse;

@Service
public class TestCaseGenerationService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model}")
    private String model;

    private final ObjectMapper objectMapper;

    public TestCaseGenerationService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    private Client getClient() {
        return Client.builder()
                .apiKey(apiKey)
                .build();
    }

    public ManualTestCaseResponse generateManualTestCases(String requirement)
            throws Exception {

        String prompt = """
You are a Senior QA Engineer.

Generate professional manual test cases.

Return ONLY valid JSON.

Do not include markdown.
Do not include explanation.
Do not wrap inside ```.

JSON format:

{
  "testCases":[
    {
      "testId":"",
      "scenario":"",
      "steps":[
        ""
      ],
      "expectedResult":"",
      "priority":""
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

        System.out.println("===== GEMINI JSON =====");
        System.out.println(json);
        System.out.println("=======================");

        return objectMapper.readValue(
                json,
                ManualTestCaseResponse.class);
    }
}