package com.pramod.qa_dashboard_backend.testcases.export;

import com.pramod.qa_dashboard_backend.testcases.entity.TestCase;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ExcelExportService {

    public ByteArrayInputStream exportTestCases(List<TestCase> testCases) throws Exception {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Manual Test Cases");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Test Case ID");
        header.createCell(1).setCellValue("Title");
        header.createCell(2).setCellValue("Steps");
        header.createCell(3).setCellValue("Expected Result");
        header.createCell(4).setCellValue("Requirement ID");

        int rowIdx = 1;
        for (TestCase tc : testCases) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(tc.getId());
            row.createCell(1).setCellValue(tc.getTitle());
            row.createCell(2).setCellValue(tc.getSteps());
            row.createCell(3).setCellValue(tc.getExpectedResult());
            row.createCell(4).setCellValue(tc.getRequirement().getId());
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();

        return new ByteArrayInputStream(out.toByteArray());
    }
}
