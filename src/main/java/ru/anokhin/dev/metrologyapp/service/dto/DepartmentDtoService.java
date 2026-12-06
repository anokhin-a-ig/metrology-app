package ru.anokhin.dev.metrologyapp.service.dto;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.anokhin.dev.metrologyapp.dto.request.DepartmentRequestDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentResponseDto;
import ru.anokhin.dev.metrologyapp.entities.Department;
import ru.anokhin.dev.metrologyapp.entities.enums.DepartmentType;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentAlreadyExistException;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentNotFoundException;
import ru.anokhin.dev.metrologyapp.service.DepartmentService;

@Service
@Transactional()
public class DepartmentDtoService {

    private final DepartmentService departmentService;

    public DepartmentDtoService(DepartmentService service) {
        this.departmentService = service;
    }

    public DepartmentResponseDto create(DepartmentRequestDto dto) {
        Department dep = new Department();
        //TODO - проработать вариант регистро независимости поиска
        if (departmentService.existByName(dto.name())) {
            throw new DepartmentAlreadyExistException("Департамент с таким именем уже существует");
        } else {
            dep.setName(dto.name());
        }
        if (dto.type() != null && !dto.type().isBlank()) {
            dep.setType(DepartmentType.valueOf(dto.type()));
        } else {
            dep.setType(DepartmentType.UNIDENTIFIED);
        }
        if (dto.parent() != null) {
            if (departmentService.existById(dto.parent())) {
                dep.setParent(departmentService.findById(dto.parent()).get());
            } else {
                throw new DepartmentNotFoundException("Родительский департамент не может быть назначен. Указанного ID не существует");
            }
        } else {
            dep.setParent(null);
        }
        Department department = departmentService.save(dep);
        return new DepartmentResponseDto(
                department.getId(),
                department.getName(),
                department.getType().name()
        );
    }
}
