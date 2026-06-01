package com.rafavinhas.taskapi.dto;

import com.rafavinhas.taskapi.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;

public record TaskDTO(
        @NotBlank String title,
        String description,
        TaskStatus status) {
}