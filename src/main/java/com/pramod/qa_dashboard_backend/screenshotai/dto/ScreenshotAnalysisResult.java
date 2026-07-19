package com.pramod.qa_dashboard_backend.screenshotai.dto;

public class ScreenshotAnalysisResult {

    private ScreenshotUploadResponse uploadResponse;
    private String analysis;

    public ScreenshotAnalysisResult() {
    }

    public ScreenshotAnalysisResult(ScreenshotUploadResponse uploadResponse, String analysis) {
        this.uploadResponse = uploadResponse;
        this.analysis = analysis;
    }

    public ScreenshotUploadResponse getUploadResponse() {
        return uploadResponse;
    }

    public void setUploadResponse(ScreenshotUploadResponse uploadResponse) {
        this.uploadResponse = uploadResponse;
    }

    public String getAnalysis() {
        return analysis;
    }

    public void setAnalysis(String analysis) {
        this.analysis = analysis;
    }
}