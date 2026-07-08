package com.pramod.qa_dashboard_backend.screenshotai.dto;

public class ScreenshotUploadResponse {

    private String fileName;
    private String fileType;
    private long fileSize;
    private String status;

    public ScreenshotUploadResponse() {
    }

    public ScreenshotUploadResponse(String fileName,
                                    String fileType,
                                    long fileSize,
                                    String status) {
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileSize = fileSize;
        this.status = status;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}