package com.pramod.qa_dashboard_backend.repository;

import com.pramod.qa_dashboard_backend.entity.TestExecution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestExecutionRepository extends JpaRepository<TestExecution, Long> {
}
