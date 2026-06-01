package com.rafavinhas.taskapi.dto;

import com.rafavinhas.taskapi.model.TaskStatus;
import java.time.LocalDateTime;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        TaskStatus status,
        LocalDateTime createdAt) {
}