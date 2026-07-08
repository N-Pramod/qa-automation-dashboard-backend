package com.pramod.qa_dashboard_backend.testcases.repository;

import com.pramod.qa_dashboard_backend.testcases.entity.Requirement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequirementRepository extends JpaRepository<Requirement, Long> {
}
