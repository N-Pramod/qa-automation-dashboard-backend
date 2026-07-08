package com.pramod.qa_dashboard_backend.testcases.service;

import com.pramod.qa_dashboard_backend.testcases.entity.Requirement;
import com.pramod.qa_dashboard_backend.testcases.entity.TestCase;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ManualTestCaseGeneratorService {

    public List<TestCase> generate(Requirement requirement) {

        List<TestCase> testCases = new ArrayList<>();

        testCases.add(createTestCase(
                "Verify login with valid credentials",
                "1. Open application\n2. Enter valid username\n3. Enter valid password\n4. Click Login",
                "User should login successfully",
                requirement
        ));

        testCases.add(createTestCase(
                "Verify login with invalid password",
                "1. Open application\n2. Enter valid username\n3. Enter invalid password\n4. Click Login",
                "Error message should be displayed",
                requirement
        ));

        testCases.add(createTestCase(
                "Verify login with invalid username",
                "1. Open application\n2. Enter invalid username\n3. Enter valid password\n4. Click Login",
                "Error message should be displayed",
                requirement
        ));

        testCases.add(createTestCase(
                "Verify empty field validation",
                "1. Open application\n2. Leave username and password empty\n3. Click Login",
                "Validation message should be displayed",
                requirement
        ));

        return testCases;
    }

    private TestCase createTestCase(
            String title,
            String steps,
            String expected,
            Requirement requirement) {

        TestCase tc = new TestCase();
        tc.setTitle(title);
        tc.setSteps(steps);
        tc.setExpectedResult(expected);
        tc.setType("MANUAL");
        tc.setRequirement(requirement);

        return tc;
    }
}
