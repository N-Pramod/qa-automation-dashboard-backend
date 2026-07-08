package com.pramod.qa_dashboard_backend.screenshotai.controller;

import com.pramod.qa_dashboard_backend.screenshotai.dto.ScreenshotUploadResponse;
import com.pramod.qa_dashboard_backend.screenshotai.service.ScreenshotStorageService;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/screenshot")
@CrossOrigin
public class ScreenshotController {

    private final ScreenshotStorageService storageService;

    public ScreenshotController(ScreenshotStorageService storageService) {
        this.storageService = storageService;
    }

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ScreenshotUploadResponse uploadScreenshot(
            @RequestParam("file") MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            return new ScreenshotUploadResponse(
                    "",
                    "",
                    0,
                    "No file selected."
            );
        }

        // Save screenshot to uploads folder
        File savedFile = storageService.save(file);

        System.out.println("==================================");
        System.out.println("Screenshot Saved Successfully");
        System.out.println("File Name : " + savedFile.getName());
        System.out.println("File Path : " + savedFile.getAbsolutePath());
        System.out.println("==================================");

        return new ScreenshotUploadResponse(
                savedFile.getName(),
                file.getContentType(),
                savedFile.length(),
                "Screenshot uploaded and saved successfully."
        );
    }
}