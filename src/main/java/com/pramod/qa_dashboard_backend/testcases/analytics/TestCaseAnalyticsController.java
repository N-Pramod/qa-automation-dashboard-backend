package com.pramod.qa_dashboard_backend.testcases.analytics;

import com.pramod.qa_dashboard_backend.testcases.repository.RequirementRepository;
import com.pramod.qa_dashboard_backend.testcases.repository.TestCaseRepository;
import com.pramod.qa_dashboard_backend.testcases.automation.repository.AutomationTestCaseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/testcases/analytics")
public class TestCaseAnalyticsController {

    private final RequirementRepository requirementRepo;
    private final TestCaseRepository testCaseRepo;
    private final AutomationTestCaseRepository automationRepo;

    public TestCaseAnalyticsController(
            RequirementRepository requirementRepo,
            TestCaseRepository testCaseRepo,
            AutomationTestCaseRepository automationRepo) {

        this.requirementRepo = requirementRepo;
        this.testCaseRepo = testCaseRepo;
        this.automationRepo = automationRepo;
    }

    @GetMapping("/summary")
    public Map<String, Object> getSummary() {

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalRequirements", requirementRepo.count());
        summary.put("manualTestCases", testCaseRepo.count());
        summary.put("automationTestCases", automationRepo.count());

        return summary;
    }
}
