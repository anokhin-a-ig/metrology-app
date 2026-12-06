package ru.anokhin.dev.metrologyapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.anokhin.dev.metrologyapp.entities.Department;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    public Optional<Department> findById(Long id);

    boolean existsByName(String name);

}
