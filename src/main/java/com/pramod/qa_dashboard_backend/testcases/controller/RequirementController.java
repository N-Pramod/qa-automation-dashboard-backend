package com.pramod.qa_dashboard_backend.testcases.controller;

import com.pramod.qa_dashboard_backend.common.ApiResponse;
import com.pramod.qa_dashboard_backend.testcases.automation.repository.AutomationTestCaseRepository;
import com.pramod.qa_dashboard_backend.testcases.entity.Requirement;
import com.pramod.qa_dashboard_backend.testcases.repository.RequirementRepository;
import com.pramod.qa_dashboard_backend.testcases.repository.TestCaseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/requirements")
public class RequirementController {

    private final RequirementRepository requirementRepository;
    private final TestCaseRepository testCaseRepository;
    private final AutomationTestCaseRepository automationTestCaseRepository;

    public RequirementController(
            RequirementRepository requirementRepository,
            TestCaseRepository testCaseRepository,
            AutomationTestCaseRepository automationTestCaseRepository) {

        this.requirementRepository = requirementRepository;
        this.testCaseRepository = testCaseRepository;
        this.automationTestCaseRepository = automationTestCaseRepository;
    }

    // ✅ Create Requirement
    @PostMapping
    public ApiResponse<Requirement> createRequirement(@RequestBody Requirement requirement) {

        Requirement saved = requirementRepository.save(requirement);

        return new ApiResponse<>(
                true,
                "Requirement created successfully",
                saved
        );
    }

    // ✅ Get All Requirements
    @GetMapping
    public ApiResponse<List<Requirement>> getAllRequirements() {

        List<Requirement> list = requirementRepository.findAll();

        return new ApiResponse<>(
                true,
                "Requirements fetched successfully",
                list
        );
    }

    // ✅ Delete Requirement
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteRequirement(@PathVariable Long id) {

        Requirement requirement = requirementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requirement not found"));

        // Delete manual test cases
        testCaseRepository.deleteAll(
                testCaseRepository.findAll()
                        .stream()
                        .filter(tc -> tc.getRequirement().getId().equals(id))
                        .toList()
        );

        // Delete automation test cases
        automationTestCaseRepository.deleteByRequirementId(id);

        // Delete requirement
        requirementRepository.delete(requirement);

        return new ApiResponse<>(
                true,
                "Requirement deleted successfully",
                null
        );
    }

    // ✅ Update Requirement
    @PutMapping("/{id}")
    public ApiResponse<Requirement> updateRequirement(
            @PathVariable Long id,
            @RequestBody Requirement updatedRequirement) {

        Requirement existing = requirementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Requirement not found"));

        existing.setDescription(updatedRequirement.getDescription());

        Requirement updated = requirementRepository.save(existing);

        return new ApiResponse<>(
                true,
                "Requirement updated successfully",
                updated
        );
    }
}
