package ru.anokhin.dev.metrologyapp.dto.response;

import ru.anokhin.dev.metrologyapp.entities.Department;
import ru.anokhin.dev.metrologyapp.entities.enums.DepartmentType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record DepartmentFindResponseDto(
        Long id,
        String name,
        DepartmentType type,
        Long parent,
        LocalDateTime createAt,
        LocalDateTime changeAt,
        boolean isArchive,
        LocalDateTime archiveAt
) {
}
