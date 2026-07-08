package com.pramod.qa_dashboard_backend.testcases.export;

import com.pramod.qa_dashboard_backend.testcases.repository.TestCaseRepository;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/export")
public class ExportController {

    private final TestCaseRepository testCaseRepository;
    private final ExcelExportService excelExportService;

    public ExportController(TestCaseRepository testCaseRepository,
                            ExcelExportService excelExportService) {
        this.testCaseRepository = testCaseRepository;
        this.excelExportService = excelExportService;
    }

    @GetMapping("/testcases/excel")
    public ResponseEntity<InputStreamResource> exportTestCasesExcel() throws Exception {

        InputStreamResource file = new InputStreamResource(
                excelExportService.exportTestCases(testCaseRepository.findAll())
        );

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=manual_test_cases.xlsx")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(file);
    }
}
