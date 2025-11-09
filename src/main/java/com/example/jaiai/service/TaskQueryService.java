package com.example.jaiai.service;

import com.example.jaiai.dto.QueryResponse;
import com.example.jaiai.entity.TaskDetails;
import com.example.jaiai.entity.TaskHistory;
import com.example.jaiai.repository.TaskDetailsRepository;
import com.example.jaiai.repository.TaskHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.ChatClient;
import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskQueryService {

    private final ChatClient chatClient;
    private final TaskDetailsRepository taskDetailsRepository;
    private final TaskHistoryRepository taskHistoryRepository;

    public QueryResponse processNaturalLanguageQuery(String userQuery) {
        try {
            log.info("Processing query: {}", userQuery);

            // Create a prompt to interpret user intent
            String prompt = buildInterpretationPrompt(userQuery);
            
            // Get LLM interpretation
            ChatResponse response = chatClient.call(new Prompt(new UserMessage(prompt)));
            String interpretation = response.getResult().getOutput().getContent();
            
            log.info("LLM interpretation: {}", interpretation);

            // Parse interpretation and execute query
            return executeQueryBasedOnInterpretation(userQuery, interpretation);

        } catch (Exception e) {
            log.error("Error processing query: {}", e.getMessage(), e);
            return new QueryResponse("Error processing query: " + e.getMessage());
        }
    }

    private String buildInterpretationPrompt(String userQuery) {
        return String.format("""
            You are a task management assistant. Analyze this user query and determine:
            1. What data they want (tasks or task history)
            2. What filters to apply (status, executor, task number, etc.)
            
            User query: "%s"
            
            Respond in this exact format:
            TYPE: [TASKS or HISTORY]
            FILTER: [status=VALUE or executor=VALUE or taskNumber=VALUE or all]
            
            Examples:
            - "show me open tasks" -> TYPE: TASKS, FILTER: status=OPEN
            - "tasks by John" -> TYPE: TASKS, FILTER: executor=John Doe
            - "history of TASK-001" -> TYPE: HISTORY, FILTER: taskNumber=TASK-001
            - "all completed tasks" -> TYPE: TASKS, FILTER: status=COMPLETED
            - "show all tasks" -> TYPE: TASKS, FILTER: all
            
            Only respond with TYPE and FILTER lines, nothing else.
            """, userQuery);
    }

    private QueryResponse executeQueryBasedOnInterpretation(String userQuery, String interpretation) {
        try {
            // Parse LLM response
            String type = extractValue(interpretation, "TYPE:");
            String filter = extractValue(interpretation, "FILTER:");

            log.info("Parsed - Type: {}, Filter: {}", type, filter);

            if (type.contains("TASKS")) {
                return executeTaskQuery(userQuery, interpretation, filter);
            } else if (type.contains("HISTORY")) {
                return executeHistoryQuery(userQuery, interpretation, filter);
            } else {
                // Default to showing all tasks
                return executeTaskQuery(userQuery, interpretation, "all");
            }

        } catch (Exception e) {
            log.error("Error executing query: {}", e.getMessage(), e);
            return new QueryResponse("Error executing query: " + e.getMessage());
        }
    }

    private QueryResponse executeTaskQuery(String userQuery, String interpretation, String filter) {
        List<TaskDetails> tasks;

        if (filter.contains("status=")) {
            String status = extractFilterValue(filter, "status");
            tasks = taskDetailsRepository.findByTaskStatus(status);
        } else if (filter.contains("executor=")) {
            String executor = extractFilterValue(filter, "executor");
            tasks = taskDetailsRepository.findByTaskExecutorName(executor);
        } else if (filter.contains("taskNumber=")) {
            String taskNumber = extractFilterValue(filter, "taskNumber");
            TaskDetails task = taskDetailsRepository.findByTaskNumber(taskNumber);
            tasks = task != null ? List.of(task) : List.of();
        } else {
            tasks = taskDetailsRepository.findAll();
        }

        return new QueryResponse(userQuery, interpretation, tasks, "tasks", tasks.size());
    }

    private QueryResponse executeHistoryQuery(String userQuery, String interpretation, String filter) {
        List<TaskHistory> history;

        if (filter.contains("taskNumber=")) {
            String taskNumber = extractFilterValue(filter, "taskNumber");
            history = taskHistoryRepository.findByTaskNumber(taskNumber);
        } else if (filter.contains("taskId=")) {
            Long taskId = Long.parseLong(extractFilterValue(filter, "taskId"));
            history = taskHistoryRepository.findByTaskId(taskId);
        } else if (filter.contains("actionBy=")) {
            String actionBy = extractFilterValue(filter, "actionBy");
            history = taskHistoryRepository.findByActionBy(actionBy);
        } else {
            history = taskHistoryRepository.findAll();
        }

        return new QueryResponse(userQuery, interpretation, history, "history", history.size());
    }

    private String extractValue(String text, String key) {
        String[] lines = text.split("\n");
        for (String line : lines) {
            if (line.trim().startsWith(key)) {
                return line.substring(line.indexOf(key) + key.length()).trim();
            }
        }
        return "";
    }

    private String extractFilterValue(String filter, String key) {
        if (filter.contains(key + "=")) {
            String value = filter.substring(filter.indexOf(key + "=") + key.length() + 1);
            // Remove any trailing text after the value
            int spaceIndex = value.indexOf(" ");
            if (spaceIndex > 0) {
                value = value.substring(0, spaceIndex);
            }
            return value.trim();
        }
        return "";
    }
}
