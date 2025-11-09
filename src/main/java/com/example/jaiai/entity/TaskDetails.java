package com.example.jaiai.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "task_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_id")
    private Long taskId;

    @Column(name = "task_number", nullable = false, unique = true, length = 50)
    private String taskNumber;

    @Column(name = "task_name", nullable = false)
    private String taskName;

    @Column(name = "task_executor_name")
    private String taskExecutorName;

    @Column(name = "task_status", nullable = false, length = 50)
    private String taskStatus;

    @Column(name = "task_notes", columnDefinition = "TEXT")
    private String taskNotes;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @Column(name = "updated_by")
    private String updatedBy;

    @PrePersist
    protected void onCreate() {
        createdDate = LocalDateTime.now();
        updatedDate = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedDate = LocalDateTime.now();
    }
}
