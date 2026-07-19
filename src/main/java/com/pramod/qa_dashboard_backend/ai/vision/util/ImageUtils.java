package com.pramod.qa_dashboard_backend.ai.vision.util;

import java.io.IOException;
import java.util.Base64;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class ImageUtils {

    public String convertToBase64(MultipartFile file) throws IOException {

        byte[] imageBytes = file.getBytes();

        return Base64.getEncoder().encodeToString(imageBytes);
    }

    public String getMimeType(MultipartFile file) {

        if (file.getContentType() != null) {
            return file.getContentType();
        }

        return "image/png";
    }
}