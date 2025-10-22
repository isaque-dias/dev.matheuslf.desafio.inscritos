package dev.matheuslf.desafio.inscritos.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ProjectRequest(@NotBlank(message = "Project name cannot be empty") String name,
                             @NotBlank(message = "Project description cannot be empty") String description,
                             @NotNull(message = "The start date must be informed") LocalDate startDate,
                             @NotNull(message = "The end date must be informed") LocalDate endDate) {
}
