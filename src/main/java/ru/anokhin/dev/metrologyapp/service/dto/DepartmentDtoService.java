package ru.anokhin.dev.metrologyapp.service.dto;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.anokhin.dev.metrologyapp.dto.request.DepartmentRequestDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentFindResponseDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentSaveResponseDto;
import ru.anokhin.dev.metrologyapp.entities.Department;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentNotFoundException;
import ru.anokhin.dev.metrologyapp.repository.dto.DepartmentDtoRepository;
import ru.anokhin.dev.metrologyapp.service.DepartmentService;

import java.util.List;

@Service
@Transactional()
public class DepartmentDtoService {

    private final DepartmentService departmentService;
    private final DepartmentDtoRepository departmentDtoRepository;

    public DepartmentDtoService(DepartmentService service, DepartmentDtoRepository departmentDtoRepository) {
        this.departmentService = service;
        this.departmentDtoRepository = departmentDtoRepository;
    }

    public DepartmentSaveResponseDto create(DepartmentRequestDto dto) {
        Department dept = new Department();
        dept.setName(dto.name());
        dept.setType(dto.type());
        if (dto.parent() != null) {
            dept.setParent(departmentService.findById(dto.parent()));
        } else {
            dept.setParent(null);
        }
        Department department = departmentService.create(dept);
        return new DepartmentSaveResponseDto(
                department.getId(),
                department.getName(),
                department.getType(),
                department.getChildren(),
                department.getCreateAt(),
                department.getChangeAt(),
                department.isArchive(),
                department.getArchiveAt()
        );
    }

    public DepartmentFindResponseDto findByIdWithoutParent(Long id) {
        return departmentDtoRepository.findByIdWithoutParent(id)
                .orElseThrow(() -> new DepartmentNotFoundException("Не найдено"));
    }

    public List<DepartmentFindResponseDto> findChildrenForDepartmentWithId(Long id) {
        return departmentDtoRepository.findChildrenForDepartmentWithId(id);
    }
}