package com.taskmanagement.repository;

import com.taskmanagement.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserEmail(String email);
    Optional<Task> findByIdAndUserEmail(Long id, String email);
    List<Task> findByReminderTimeBeforeAndReminderSentFalse(LocalDateTime now);
    List<Task> findByUserEmailAndIsCompletedFalse(String email);
    List<Task> findByUserEmailAndIsCompletedTrue(String email);
    List<Task> findByReminderTimeBeforeAndIsCompletedFalse(LocalDateTime now);
}
