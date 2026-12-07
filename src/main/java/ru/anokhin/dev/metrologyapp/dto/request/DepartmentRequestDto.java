package ru.anokhin.dev.metrologyapp.dto.request;

import ru.anokhin.dev.metrologyapp.entities.enums.DepartmentType;

/**
 * DTO запроса
 * @param name - имя департамента (String)
 * @param type - тип департамента (String)
 * @param parent - родитель (Long)
 */
public record DepartmentRequestDto(
        String name,
        DepartmentType type,
        Long parent
) {
}
