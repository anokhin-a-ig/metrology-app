package ru.anokhin.dev.metrologyapp.service.dto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.anokhin.dev.metrologyapp.dto.request.DepartmentRequestDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentFindResponseDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentSaveResponseDto;
import ru.anokhin.dev.metrologyapp.entities.Department;
import ru.anokhin.dev.metrologyapp.entities.enums.DepartmentType;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentAlreadyExistException;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentNotFoundException;
import ru.anokhin.dev.metrologyapp.repository.DepartmentRepository;
import ru.anokhin.dev.metrologyapp.repository.dto.DepartmentDtoRepository;
import ru.anokhin.dev.metrologyapp.service.DepartmentService;

import java.util.List;

@Service
@Transactional()
public class DepartmentDtoService {

    private final DepartmentService departmentService;
    private final DepartmentDtoRepository departmentDtoRepository;
    private final DepartmentRepository departmentRepository;

    public DepartmentDtoService(DepartmentService service, DepartmentDtoRepository departmentDtoRepository, DepartmentRepository departmentRepository, DepartmentRepository departmentRepository1) {
        this.departmentService = service;
        this.departmentDtoRepository = departmentDtoRepository;
        this.departmentRepository = departmentRepository1;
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

    @Transactional(readOnly = true)
    public DepartmentFindResponseDto findByIdWithoutParent(Long id) {
        return departmentDtoRepository.findByIdWithoutParent(id)
                .orElseThrow(() -> new DepartmentNotFoundException("Не найдено"));
    }

    @Transactional(readOnly = true)
    public List<DepartmentFindResponseDto> findChildrenForDepartmentWithId(Long id) {
        return departmentDtoRepository.findChildrenForDepartmentWithId(id);
    }

    public DepartmentFindResponseDto update(DepartmentRequestDto dto, Long id) {
        Department dept = departmentService.findById(id); // Получили департамент по ID
        if (departmentRepository.existsByName(dto.name())) {
            throw new DepartmentAlreadyExistException("департамент с name:" + dto.name() + " уже существует");
        }
        dept.setName(dto.name());
        dept.setType(dto.type());
        dept.setParent(departmentService.findById(dto.parent()));
        Department department = departmentService.update(dept);
        return new DepartmentFindResponseDto(
                department.getId(),
                department.getName(),
                department.getType(),
                department.getParent().getId(),
                department.getCreateAt(),
                department.getChangeAt(),
                department.isArchive(),
                department.getArchiveAt()
        );
    }

    public DepartmentFindResponseDto setArchive(Long id) {
        Department dept = departmentService.findById(id); // Получили департамент по ID
        Department department = departmentService.setArchive(dept);
        return new DepartmentFindResponseDto(
                department.getId(),
                department.getName(),
                department.getType(),
                department.getParent().getId(),
                department.getCreateAt(),
                department.getChangeAt(),
                department.isArchive(),
                department.getArchiveAt()
        );
    }

    @Transactional(readOnly = true)
    public List<DepartmentFindResponseDto> findAllWithPageable(Integer limit, Integer offset) {
        Pageable pageable = PageRequest.of(offset, limit, Sort.by(Sort.Direction.ASC, "id"));
        Page<Department> departmentPage = departmentDtoRepository.findAll(pageable);
        return departmentPage.stream()
        .map(dep -> new DepartmentFindResponseDto(
                dep.getId(),
                dep.getName(),
                dep.getType(),
                dep.getParent().getId(),
                dep.getCreateAt(),
                dep.getChangeAt(),
                dep.isArchive(),
                dep.getArchiveAt()
        )).toList();
    }
}