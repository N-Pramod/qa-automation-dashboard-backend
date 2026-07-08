package com.pramod.qa_dashboard_backend.ai;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/ai")
public class AutomationAIGeneratorController {

    private final GroqAIService groqAIService;

    public AutomationAIGeneratorController(GroqAIService groqAIService) {
        this.groqAIService = groqAIService;
    }

    @PostMapping("/generate-automation")
    public Map<String,String> generateAutomation(@RequestBody String requirement){

        String prompt =
                "Generate Selenium TestNG automation code for this test case:\n\n"
                + requirement +
                "\n\nReturn Java code only.";

        String aiResponse = groqAIService.generateTestCases(prompt);

        Map<String,String> result = new HashMap<>();
        result.put("code", aiResponse);

        return result;
    }
}