package ru.anokhin.dev.metrologyapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentFindResponseDto;
import ru.anokhin.dev.metrologyapp.entities.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    boolean existsByName(String name);



}
