package com.pramod.qa_dashboard_backend.testcases.repository;

import com.pramod.qa_dashboard_backend.testcases.entity.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestCaseRepository extends JpaRepository<TestCase, Long> {
}