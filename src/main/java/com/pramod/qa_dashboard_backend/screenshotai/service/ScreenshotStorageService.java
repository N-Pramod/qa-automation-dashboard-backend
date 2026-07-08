package com.pramod.qa_dashboard_backend.screenshotai.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class ScreenshotStorageService {

    public File save(MultipartFile multipartFile) throws IOException {

        // Project root directory
        String projectPath = System.getProperty("user.dir");

        // uploads folder inside project
        File uploadDirectory = new File(projectPath, "uploads");

        if (!uploadDirectory.exists()) {
            uploadDirectory.mkdirs();
        }

        File destination = new File(uploadDirectory, multipartFile.getOriginalFilename());

        System.out.println("Saving to:");
        System.out.println(destination.getAbsolutePath());

        multipartFile.transferTo(destination);

        return destination;
    }
}