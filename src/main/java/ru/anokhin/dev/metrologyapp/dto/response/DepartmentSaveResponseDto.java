package ru.anokhin.dev.metrologyapp.dto.response;

import org.springframework.cglib.core.Local;
import ru.anokhin.dev.metrologyapp.entities.Department;
import ru.anokhin.dev.metrologyapp.entities.enums.DepartmentType;

import java.time.LocalDateTime;
import java.util.List;

public record DepartmentSaveResponseDto(
        Long id,
        String name,
        DepartmentType departmentType,
        List<Department> children,
        LocalDateTime createAt,
        LocalDateTime changeAt,
        boolean isArchive,
        LocalDateTime archiveAt
) {
}
