package com.pramod.qa_dashboard_backend.ai.vision;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import com.pramod.qa_dashboard_backend.ai.vision.util.ImageUtils;

@Service
public class GeminiVisionService {

    private final ImageUtils imageUtils;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model}")
    private String model;

    public GeminiVisionService(ImageUtils imageUtils) {
        this.imageUtils = imageUtils;
    }

    private Client getClient() {
        return Client.builder()
                .apiKey(apiKey)
                .build();
    }

    public String testConnection() {

        Client client = getClient();

        GenerateContentResponse response =
                client.models.generateContent(
                        model,
                        "Reply with exactly: Gemini Connection Successful",
                        null);

        return response.text();
    }

    public String analyzeImage(File file) throws IOException {

        byte[] imageBytes = Files.readAllBytes(file.toPath());

        String mimeType = Files.probeContentType(file.toPath());

        if (mimeType == null) {
            mimeType = "image/jpeg";
        }

        Content content = Content.fromParts(

                Part.fromText("""
                        Analyze this application screenshot.

                        Return the answer in the following format:

                        Screen Name:
                        Summary:
                        UI Elements:
                        Possible User Actions:
                        Test Scenarios:

                        Keep the response professional and concise.
                        """),

                Part.fromBytes(imageBytes, mimeType)

        );

        Client client = getClient();

        GenerateContentResponse response =
                client.models.generateContent(
                        model,
                        content,
                        null);

        System.out.println("========== GEMINI RESPONSE ==========");
        System.out.println(response);
        System.out.println("=====================================");

        return response.text();
    }
}