package ru.anokhin.dev.metrologyapp.repository.dto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.anokhin.dev.metrologyapp.dto.request.DepartmentRequestDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentFindResponseDto;
import ru.anokhin.dev.metrologyapp.entities.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentDtoRepository extends JpaRepository<Department, Long> {

    @Query("""
            SELECT
            d.id, d.name, d.type, d.parent.id, d.createAt, d.changeAt, d.isArchive, d.archiveAt
            FROM Department d WHERE d.id = :id
            """)
    Optional<DepartmentFindResponseDto> findByIdWithoutParent(Long id);


    @Query("""
            SELECT d.id, d.name, d.type, d.parent.id, d.createAt, d.changeAt, d.isArchive, d.archiveAt FROM Department d WHERE d.parent.id = :id
            """)
    List<DepartmentFindResponseDto> findChildrenForDepartmentWithId(Long id);
}
