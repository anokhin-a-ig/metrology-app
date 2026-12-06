package ru.anokhin.dev.metrologyapp.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.anokhin.dev.metrologyapp.entities.Department;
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

    public boolean existById(Long id) {
        return departmentRepository.existsById(id);
    }

    public Optional<Department> findById(Long id) {
        return departmentRepository.findById(id);
    }

    public Department save(Department department) {
        department.setArchive(false);
        department.setArchiveAt(null);
        department.setCreateAt(LocalDateTime.now());
        department.setChangeAt(LocalDateTime.now());
        return departmentRepository.save(department);
    }

    public boolean existByName(String name) {
        return departmentRepository.existsByName(name);
    }

    ;
}
