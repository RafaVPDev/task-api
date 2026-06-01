package com.rafavinhas.taskapi.controller;

import com.rafavinhas.taskapi.dto.TaskDTO;
import com.rafavinhas.taskapi.dto.TaskResponseDTO;
import com.rafavinhas.taskapi.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAll(Principal principal) {
        return ResponseEntity.ok(taskService.findAllByUser(principal.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getById(@PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(taskService.findById(id, principal.getName()));
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(
            @Valid @RequestBody TaskDTO dto,
            Principal principal) {
        return ResponseEntity.status(201).body(taskService.create(dto, principal.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody TaskDTO dto,
            Principal principal) {
        return ResponseEntity.ok(taskService.update(id, dto, principal.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Principal principal) {
        taskService.delete(id, principal.getName());
        return ResponseEntity.noContent().build();
    }
}