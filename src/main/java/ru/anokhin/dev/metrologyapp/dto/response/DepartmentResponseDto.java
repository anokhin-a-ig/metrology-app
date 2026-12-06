package ru.anokhin.dev.metrologyapp.dto.response;

import ru.anokhin.dev.metrologyapp.entities.Department;

import java.util.List;

public record DepartmentResponseDto(
        Long id,
        String name,
        String departmentType
) {
}
