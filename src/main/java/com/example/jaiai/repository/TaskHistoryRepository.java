package com.example.jaiai.repository;

import com.example.jaiai.entity.TaskHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskHistoryRepository extends JpaRepository<TaskHistory, Long> {

    List<TaskHistory> findByTaskId(Long taskId);

    List<TaskHistory> findByTaskNumber(String taskNumber);

    List<TaskHistory> findByActionBy(String actionBy);

    @Query("SELECT h FROM TaskHistory h WHERE h.taskId = :taskId ORDER BY h.actionDate DESC")
    List<TaskHistory> findByTaskIdOrderByActionDateDesc(@Param("taskId") Long taskId);

    @Query(value = "SELECT * FROM task_history WHERE task_number = :taskNumber ORDER BY action_date DESC", nativeQuery = true)
    List<TaskHistory> findHistoryByTaskNumberNative(@Param("taskNumber") String taskNumber);
}
