package dev.matheuslf.desafio.inscritos.dto.response;

import java.time.LocalDate;
import java.util.Set;

public record ProjectResponse(
        Long id,
        String name,
        String description,
        LocalDate startDate,
        LocalDate endDate,
        Set<TaskResponse> tasks
) {
}
