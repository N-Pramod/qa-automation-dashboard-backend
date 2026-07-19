package com.pramod.qa_dashboard_backend.ai.vision.dto;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public class GeminiRequest {

    private List<Content> contents;

    public GeminiRequest() {
    }

    public GeminiRequest(List<Content> contents) {
        this.contents = contents;
    }

    public List<Content> getContents() {
        return contents;
    }

    public void setContents(List<Content> contents) {
        this.contents = contents;
    }

    // ==========================
    // Content
    // ==========================
    public static class Content {

        private List<Part> parts;

        public Content() {
        }

        public Content(List<Part> parts) {
            this.parts = parts;
        }

        public List<Part> getParts() {
            return parts;
        }

        public void setParts(List<Part> parts) {
            this.parts = parts;
        }
    }

    // ==========================
    // Part
    // ==========================
    public static class Part {

        private String text;
        @JsonProperty("inline_data")
        private InlineData inlineData;

        public Part() {
        }

        // Constructor for text
        public Part(String text) {
            this.text = text;
        }

        // Constructor for image
        public Part(InlineData inlineData) {
            this.inlineData = inlineData;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public InlineData getInlineData() {
            return inlineData;
        }

        public void setInlineData(InlineData inlineData) {
            this.inlineData = inlineData;
        }
    }

    // ==========================
    // InlineData (Image)
    // ==========================
    public static class InlineData {

    	@JsonProperty("mime_type")
    	private String mimeType;
        private String data;

        public InlineData() {
        }

        public InlineData(String mimeType, String data) {
            this.mimeType = mimeType;
            this.data = data;
        }

        public String getMimeType() {
            return mimeType;
        }

        public void setMimeType(String mimeType) {
            this.mimeType = mimeType;
        }

        public String getData() {
            return data;
        }

        public void setData(String data) {
            this.data = data;
        }
    }
}