package com.pramod.qa_dashboard_backend.testcases.automation.repository;

import com.pramod.qa_dashboard_backend.testcases.automation.entity.AutomationTestCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface AutomationTestCaseRepository 
        extends JpaRepository<AutomationTestCase, Long> {

    List<AutomationTestCase> findByRequirementId(Long requirementId);

    @Transactional
    void deleteByRequirementId(Long requirementId);
    
}
