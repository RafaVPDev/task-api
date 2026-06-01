package com.rafavinhas.taskapi.service;

import com.rafavinhas.taskapi.dto.TaskDTO;
import com.rafavinhas.taskapi.dto.TaskResponseDTO;
import com.rafavinhas.taskapi.model.Task;
import com.rafavinhas.taskapi.model.TaskStatus;
import com.rafavinhas.taskapi.repository.TaskRepository;
import com.rafavinhas.taskapi.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskResponseDTO create(TaskDTO dto, String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        Task task = new Task();
        task.setTitle(dto.title());
        task.setDescription(dto.description());
        task.setStatus(dto.status() != null ? dto.status() : TaskStatus.PENDING);
        task.setUser(user);
        return toResponse(taskRepository.save(task));
    }

    public List<TaskResponseDTO> findAllByUser(String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return taskRepository.findByUserId(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TaskResponseDTO findById(Long id, String username) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));
        validateOwnership(task, username);
        return toResponse(task);
    }

    public TaskResponseDTO update(Long id, TaskDTO dto, String username) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));
        validateOwnership(task, username);
        task.setTitle(dto.title());
        task.setDescription(dto.description());
        if (dto.status() != null)
            task.setStatus(dto.status());
        return toResponse(taskRepository.save(task));
    }

    public void delete(Long id, String username) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));
        validateOwnership(task, username);
        taskRepository.delete(task);
    }

    private void validateOwnership(Task task, String username) {
        if (!task.getUser().getUsername().equals(username)) {
            throw new AccessDeniedException("Not your task");
        }
    }

    private TaskResponseDTO toResponse(Task task) {
        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt());
    }
}