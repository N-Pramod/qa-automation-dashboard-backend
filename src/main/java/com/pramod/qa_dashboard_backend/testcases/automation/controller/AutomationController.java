package com.pramod.qa_dashboard_backend.testcases.automation.controller;

import com.pramod.qa_dashboard_backend.testcases.automation.entity.AutomationTestCase;
import com.pramod.qa_dashboard_backend.testcases.automation.repository.AutomationTestCaseRepository;
import com.pramod.qa_dashboard_backend.testcases.automation.service.AutomationCodeGeneratorService;
import com.pramod.qa_dashboard_backend.testcases.repository.TestCaseRepository;
import com.pramod.qa_dashboard_backend.testcases.entity.TestCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/automation")
public class AutomationController {

    private final TestCaseRepository testCaseRepository;
    private final AutomationTestCaseRepository automationRepository;
    private final AutomationCodeGeneratorService generatorService;

    public AutomationController(
            TestCaseRepository testCaseRepository,
            AutomationTestCaseRepository automationRepository,
            AutomationCodeGeneratorService generatorService) {

        this.testCaseRepository = testCaseRepository;
        this.automationRepository = automationRepository;
        this.generatorService = generatorService;
    }

    // 🔥 FIXED VERSION – Accepts requirementId
    @PostMapping("/generate/{requirementId}")
    public List<AutomationTestCase> generateAutomation(@PathVariable Long requirementId) {

        // Get all manual test cases for this requirement
        List<TestCase> testCases = testCaseRepository.findAll()
                .stream()
                .filter(tc -> tc.getRequirement().getId().equals(requirementId))
                .toList();

        if (testCases.isEmpty()) {
            throw new RuntimeException("No manual test cases found for this requirement");
        }

        // Generate automation for each manual test case
        List<AutomationTestCase> automationCases = testCases.stream()
                .map(generatorService::generate)
                .toList();

        // Save all automation test cases
        return automationRepository.saveAll(automationCases);
    }

    @GetMapping
    public List<AutomationTestCase> getAllAutomationTests() {
        return automationRepository.findAll();
    }

    @GetMapping("/export/json")
    public List<AutomationTestCase> exportAutomationJson() {
        return automationRepository.findAll();
    }
}
