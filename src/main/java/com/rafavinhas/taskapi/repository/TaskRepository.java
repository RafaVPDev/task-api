package com.rafavinhas.taskapi.repository;
import com.rafavinhas.taskapi.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserId(Long userId);
    // Spring gera o SQL automaticamente pelo nome do método
}