package com.pramod.qa_dashboard_backend.execution.controller;

import com.pramod.qa_dashboard_backend.execution.entity.Execution;
import com.pramod.qa_dashboard_backend.execution.repository.ExecutionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/executions")
@CrossOrigin
public class ExecutionController {

    private final ExecutionRepository repository;

    public ExecutionController(ExecutionRepository repository) {
        this.repository = repository;
    }

    // 🔹 Jenkins will call this
    @PostMapping("/add")
    public Execution addExecution(@RequestBody Execution execution) {
        return repository.save(execution);
    }

    // 🔹 Frontend will call this
    @GetMapping("/recent")
    public List<Execution> getRecentExecutions() {
        return repository.findTop5ByOrderByIdDesc();
    }
}