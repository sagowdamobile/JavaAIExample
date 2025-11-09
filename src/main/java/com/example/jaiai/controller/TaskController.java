package com.example.jaiai.controller;

import com.example.jaiai.dto.QueryRequest;
import com.example.jaiai.dto.QueryResponse;
import com.example.jaiai.entity.TaskDetails;
import com.example.jaiai.entity.TaskHistory;
import com.example.jaiai.repository.TaskDetailsRepository;
import com.example.jaiai.repository.TaskHistoryRepository;
import com.example.jaiai.service.TaskQueryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Slf4j
public class TaskController {

    private final TaskQueryService taskQueryService;
    private final TaskDetailsRepository taskDetailsRepository;
    private final TaskHistoryRepository taskHistoryRepository;

    @PostMapping("/query")
    public ResponseEntity<QueryResponse> processQuery(@RequestBody QueryRequest request) {
        log.info("Received query request: {}", request.getUserQuery());
        
        if (request.getUserQuery() == null || request.getUserQuery().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(new QueryResponse("Query cannot be empty"));
        }

        QueryResponse response = taskQueryService.processNaturalLanguageQuery(request.getUserQuery());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/tasks")
    public ResponseEntity<List<TaskDetails>> getAllTasks() {
        return ResponseEntity.ok(taskDetailsRepository.findAll());
    }

    @GetMapping("/tasks/{taskNumber}")
    public ResponseEntity<TaskDetails> getTask(@PathVariable String taskNumber) {
        TaskDetails task = taskDetailsRepository.findByTaskNumber(taskNumber);
        if (task == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(task);
    }

    @GetMapping("/history")
    public ResponseEntity<List<TaskHistory>> getAllHistory() {
        return ResponseEntity.ok(taskHistoryRepository.findAll());
    }

    @GetMapping("/history/{taskNumber}")
    public ResponseEntity<List<TaskHistory>> getTaskHistory(@PathVariable String taskNumber) {
        return ResponseEntity.ok(taskHistoryRepository.findByTaskNumber(taskNumber));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("JavaAIExample API is running!");
    }
}
