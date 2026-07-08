package com.pramod.qa_dashboard_backend.parser;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

@Component
public class TestNgReportParser {

    public TestNgResult parse(File xmlFile) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);

            Element root = document.getDocumentElement();

            int total = Integer.parseInt(root.getAttribute("total"));
            int passed = Integer.parseInt(root.getAttribute("passed"));
            int failed = Integer.parseInt(root.getAttribute("failed"));
            int skipped = Integer.parseInt(root.getAttribute("skipped"));

            return new TestNgResult(total, passed, failed, skipped);

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse TestNG report", e);
        }
    }
}
