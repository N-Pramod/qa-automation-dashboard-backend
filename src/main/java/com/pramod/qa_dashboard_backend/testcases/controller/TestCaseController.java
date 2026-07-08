package com.pramod.qa_dashboard_backend.testcases.controller;

import com.pramod.qa_dashboard_backend.testcases.entity.Requirement;
import com.pramod.qa_dashboard_backend.testcases.entity.TestCase;
import com.pramod.qa_dashboard_backend.testcases.repository.RequirementRepository;
import com.pramod.qa_dashboard_backend.testcases.repository.TestCaseRepository;
import com.pramod.qa_dashboard_backend.testcases.service.ManualTestCaseGeneratorService;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/testcases")
public class TestCaseController {

    private final RequirementRepository requirementRepository;
    private final TestCaseRepository testCaseRepository;
    private final ManualTestCaseGeneratorService generatorService;

    public TestCaseController(
            RequirementRepository requirementRepository,
            TestCaseRepository testCaseRepository,
            ManualTestCaseGeneratorService generatorService) {

        this.requirementRepository = requirementRepository;
        this.testCaseRepository = testCaseRepository;
        this.generatorService = generatorService;
    }

    @PostMapping("/generate/{requirementId}")
    public List<TestCase> generateTestCases(@PathVariable Long requirementId) {

        Requirement requirement = requirementRepository.findById(requirementId)
                .orElseThrow(() -> new RuntimeException("Requirement not found"));

        List<TestCase> testCases = generatorService.generate(requirement);

        return testCaseRepository.saveAll(testCases);
    }

    @GetMapping
    public List<TestCase> getAllTestCases() {
        return testCaseRepository.findAll();
    }
    @GetMapping("/requirement/{requirementId}")
    public List<TestCase> getTestCasesByRequirement(@PathVariable Long requirementId) {
        return testCaseRepository.findAll()
                .stream()
                .filter(tc -> tc.getRequirement().getId().equals(requirementId))
                .toList();
    }

    @GetMapping("/export")
    public void exportTestCases(HttpServletResponse response) throws Exception {

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=testcases.xlsx");

        List<TestCase> testCases = testCaseRepository.findAll();

        org.apache.poi.ss.usermodel.Workbook workbook =
                new org.apache.poi.xssf.usermodel.XSSFWorkbook();

        org.apache.poi.ss.usermodel.Sheet sheet =
                workbook.createSheet("Test Cases");

        // Header row
        org.apache.poi.ss.usermodel.Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Requirement");
        headerRow.createCell(2).setCellValue("Type");
        headerRow.createCell(3).setCellValue("Title");

        int rowNum = 1;

        for (TestCase tc : testCases) {
            org.apache.poi.ss.usermodel.Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(tc.getId());
            row.createCell(1).setCellValue(tc.getRequirement().getDescription());
            row.createCell(2).setCellValue(tc.getType());
            row.createCell(3).setCellValue(tc.getTitle());
        }

        workbook.write(response.getOutputStream());
        workbook.close();
    }

}
