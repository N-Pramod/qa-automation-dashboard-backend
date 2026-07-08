package com.pramod.qa_dashboard_backend.ai;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SmartTestCaseEngine {

    public List<Map<String, String>> generateSmartTestCases(String requirement) {

        String lower = requirement.toLowerCase();
        List<Map<String, String>> results = new ArrayList<>();

        String action = detectAction(lower);
        String entity = detectEntity(lower);

        List<String> categories = List.of("POSITIVE", "NEGATIVE", "EDGE", "SECURITY");

        // Generate dynamic cases
        results.add(build("Verify " + action + " with valid " + entity, "POSITIVE", "HIGH"));
        results.add(build("Verify " + action + " with invalid " + entity, "NEGATIVE", "HIGH"));
        results.add(build("Verify " + action + " when " + entity + " field is empty", "NEGATIVE", "MEDIUM"));
        results.add(build("Verify " + action + " with boundary value length", "EDGE", "MEDIUM"));
        results.add(build("Verify " + action + " with special characters", "EDGE", "LOW"));
        results.add(build("Verify " + action + " under concurrent usage", "EDGE", "MEDIUM"));
        results.add(build("Verify " + action + " with SQL injection attempt", "SECURITY", "HIGH"));
        results.add(build("Verify " + action + " with XSS payload", "SECURITY", "HIGH"));
        results.add(build("Verify system response time during " + action, "EDGE", "LOW"));

        return results;
    }

    private String detectAction(String text) {
        if (text.contains("login")) return "login";
        if (text.contains("register") || text.contains("signup")) return "registration";
        if (text.contains("payment")) return "payment";
        if (text.contains("search")) return "search";
        if (text.contains("transfer")) return "transfer";
        if (text.contains("update")) return "update";
        if (text.contains("delete")) return "delete";
        return "operation";
    }

    private String detectEntity(String text) {
        if (text.contains("password")) return "password";
        if (text.contains("account")) return "account";
        if (text.contains("user")) return "user";
        if (text.contains("card")) return "card details";
        if (text.contains("product")) return "product";
        return "input data";
    }

    private Map<String, String> build(String description, String category, String priority) {
        Map<String, String> map = new HashMap<>();
        map.put("description", description);
        map.put("category", category);
        map.put("priority", priority);
        return map;
    }
}