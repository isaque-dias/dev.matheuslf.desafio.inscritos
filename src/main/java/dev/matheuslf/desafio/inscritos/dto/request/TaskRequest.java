package dev.matheuslf.desafio.inscritos.dto.request;

import dev.matheuslf.desafio.inscritos.model.enums.Priority;
import dev.matheuslf.desafio.inscritos.model.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record TaskRequest(@NotBlank(message = "Task Title cannot be empty") String title,
                          @NotBlank(message = "Task description cannot be empty") String description,
                          @NotNull(message = "The task status must be reported") Status status,
                          @NotNull(message = "The priority of the task must be informed")Priority priority,
                          @NotNull(message = "The due date must be informed") LocalDate dueDate,
                          @NotNull(message = "The project ID must be entered") Long projectId) {
}
