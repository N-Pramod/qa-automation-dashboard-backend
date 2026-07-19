package com.pramod.qa_dashboard_backend.screenshotai.controller;

import java.io.File;
import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.pramod.qa_dashboard_backend.ai.vision.GeminiVisionService;
import com.pramod.qa_dashboard_backend.screenshotai.dto.ScreenshotAnalysisResult;
import com.pramod.qa_dashboard_backend.screenshotai.dto.ScreenshotUploadResponse;
import com.pramod.qa_dashboard_backend.screenshotai.service.ScreenshotStorageService;

@RestController
@RequestMapping("/screenshot")
@CrossOrigin
public class ScreenshotController {

    private final ScreenshotStorageService storageService;
    private final GeminiVisionService geminiVisionService;

    public ScreenshotController(ScreenshotStorageService storageService,
                                GeminiVisionService geminiVisionService) {
        this.storageService = storageService;
        this.geminiVisionService = geminiVisionService;
    }

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ScreenshotAnalysisResult uploadScreenshot(
            @RequestParam("file") MultipartFile file) throws IOException {

        if (file.isEmpty()) {

            ScreenshotUploadResponse response =
                    new ScreenshotUploadResponse(
                            "",
                            "",
                            0,
                            "No file selected."
                    );

            return new ScreenshotAnalysisResult(
                    response,
                    "No analysis performed."
            );
        }

        // Save screenshot
        File savedFile = storageService.save(file);

        System.out.println("==================================");
        System.out.println("Screenshot Saved Successfully");
        System.out.println("File Name : " + savedFile.getName());
        System.out.println("File Path : " + savedFile.getAbsolutePath());
        System.out.println("==================================");

        ScreenshotUploadResponse uploadResponse =
                new ScreenshotUploadResponse(
                        savedFile.getName(),
                        file.getContentType(),
                        savedFile.length(),
                        "Screenshot uploaded and saved successfully."
                );

        try {

            // Analyze the SAVED file
            String analysis = geminiVisionService.analyzeImage(savedFile);

            return new ScreenshotAnalysisResult(
                    uploadResponse,
                    analysis
            );

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException("Failed to analyze screenshot.", e);
        }
    }
}