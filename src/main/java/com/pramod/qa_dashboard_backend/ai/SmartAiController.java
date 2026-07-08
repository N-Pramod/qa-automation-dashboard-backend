package com.pramod.qa_dashboard_backend.ai;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/smart-ai")
public class SmartAiController {

    private final SmartTestCaseEngine engine;

    public SmartAiController(SmartTestCaseEngine engine) {
        this.engine = engine;
    }

    @PostMapping("/generate")
    public List<Map<String,String>> generate(@RequestBody String requirement) {
        return engine.generateSmartTestCases(requirement);
    }
}