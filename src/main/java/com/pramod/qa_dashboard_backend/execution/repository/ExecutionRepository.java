package com.pramod.qa_dashboard_backend.execution.repository;

import com.pramod.qa_dashboard_backend.execution.entity.Execution;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExecutionRepository extends JpaRepository<Execution, Long> {

    List<Execution> findTop5ByOrderByIdDesc();
}