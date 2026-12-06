package ru.anokhin.dev.metrologyapp.dto.request;

/**
 * DTO запроса
 * @param name - имя департамента (String)
 * @param type - тип департамента (String)
 * @param parent - родитель (Long)
 */
public record DepartmentRequestDto(
        String name,
        String type,
        Long parent
) {
}
