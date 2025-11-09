package com.example.jaiai.repository;

import com.example.jaiai.entity.TaskDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskDetailsRepository extends JpaRepository<TaskDetails, Long> {

    List<TaskDetails> findByTaskStatus(String taskStatus);

    List<TaskDetails> findByTaskExecutorName(String executorName);

    TaskDetails findByTaskNumber(String taskNumber);

    List<TaskDetails> findByTaskStatusAndTaskExecutorName(String status, String executorName);

    @Query("SELECT t FROM TaskDetails t WHERE LOWER(t.taskName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<TaskDetails> searchByTaskName(@Param("keyword") String keyword);

    @Query(value = "SELECT * FROM task_details WHERE task_status = :status", nativeQuery = true)
    List<TaskDetails> findByStatusNative(@Param("status") String status);
}
