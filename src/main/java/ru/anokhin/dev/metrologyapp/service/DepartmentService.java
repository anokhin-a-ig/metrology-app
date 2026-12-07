package ru.anokhin.dev.metrologyapp.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentFindResponseDto;
import ru.anokhin.dev.metrologyapp.entities.Department;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentAlreadyExistException;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentNotFoundException;
import ru.anokhin.dev.metrologyapp.repository.DepartmentRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository repository) {
        this.departmentRepository = repository;
    }

    public Department create(Department department) {
        if (departmentRepository.existsByName(department.getName())) {
            throw new DepartmentAlreadyExistException("департамент с таким именем уже существует");
        }
        department.setCreateAt(LocalDateTime.now());
        department.setChangeAt(LocalDateTime.now());
        department.setArchive(false);
        department.setArchiveAt(null);
        return departmentRepository.save(department);
    }

    public Department findById(Long id) {
        return departmentRepository.findById(id).orElseThrow(() ->
                new DepartmentNotFoundException("Департамента с ID:" + id + " не найдено"));
    }
}
