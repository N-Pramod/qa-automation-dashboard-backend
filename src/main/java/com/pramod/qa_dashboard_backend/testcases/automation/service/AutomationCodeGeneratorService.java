package com.pramod.qa_dashboard_backend.testcases.automation.service;

import com.pramod.qa_dashboard_backend.testcases.automation.entity.AutomationTestCase;
import com.pramod.qa_dashboard_backend.testcases.entity.TestCase;
import org.springframework.stereotype.Service;

@Service
public class AutomationCodeGeneratorService {

    public AutomationTestCase generate(TestCase testCase) {

        AutomationTestCase automation = new AutomationTestCase();

        String className = "LoginTest";
        String methodName = formatMethodName(testCase.getTitle());

        String code =
                "import org.testng.annotations.Test;\n\n" +
                "public class " + className + " {\n\n" +
                "    @Test\n" +
                "    public void " + methodName + "() {\n" +
                "        // TODO: Initialize WebDriver\n" +
                "        // TODO: Navigate to application URL\n" +
                "        // TODO: Perform steps\n" +
                "        // TODO: Add assertions\n" +
                "    }\n" +
                "}";

        automation.setClassName(className);
        automation.setMethodName(methodName);
        automation.setCode(code);
        automation.setRequirementId(testCase.getRequirement().getId());

        return automation;
    }

    private String formatMethodName(String title) {
        return title.replaceAll("[^a-zA-Z ]", "")
                    .replaceAll(" ", "")
                    .replaceFirst("^.", 
                        String.valueOf(title.charAt(0)).toLowerCase());
    }
}
