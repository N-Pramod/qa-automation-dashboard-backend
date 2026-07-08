package com.pramod.qa_dashboard_backend.ai;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

import java.util.*;

@Service
public class GroqAIService {
	
	@Value("${groq.api.url}")
	private String API_URL;

	@Value("${groq.api.key}")
	private String API_KEY;

    public String generateTestCases(String requirement) {

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(API_KEY);
        headers.setContentType(MediaType.APPLICATION_JSON);

        String prompt =
        		"You are a senior QA engineer.\n" +
        		"Generate 5 professional test cases for the following requirement.\n\n" +
        		requirement +
        		"\n\nReturn JSON format like this:\n" +
        		"[{title:'',priority:'',steps:['',''],expectedResult:''}]";

        Map<String,Object> message = new HashMap<>();
        message.put("role","user");
        message.put("content", prompt);

        Map<String,Object> body = new HashMap<>();
        body.put("model","llama-3.1-8b-instant");
        body.put("messages", List.of(message));
        body.put("temperature",0.3);

        HttpEntity<Map<String,Object>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<Map> response =
                restTemplate.exchange(API_URL, HttpMethod.POST, request, Map.class);

        List choices = (List) response.getBody().get("choices");
        Map firstChoice = (Map) choices.get(0);
        Map messageResponse = (Map) firstChoice.get("message");

        return messageResponse.get("content").toString();
    }
}