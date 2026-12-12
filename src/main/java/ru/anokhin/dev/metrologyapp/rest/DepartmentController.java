package ru.anokhin.dev.metrologyapp.rest;

import org.springframework.context.annotation.Description;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.anokhin.dev.metrologyapp.dto.request.DepartmentRequestDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentFindResponseDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentSaveResponseDto;
import ru.anokhin.dev.metrologyapp.entities.Department;
import ru.anokhin.dev.metrologyapp.service.dto.DepartmentDtoService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/department")
public class DepartmentController {

    private final DepartmentDtoService departmentDtoService;

    public DepartmentController(DepartmentDtoService service) {
        this.departmentDtoService = service;
    }


    @PostMapping("/new")
    @Description("Добавление нового департамента")
    public ResponseEntity<DepartmentSaveResponseDto> create(@RequestBody DepartmentRequestDto dto) {
        return ResponseEntity.ok(departmentDtoService.create(dto));
    }

    @GetMapping("/{id}")
    @Description("Получение департамента по ID")
    public ResponseEntity<DepartmentFindResponseDto> find(@PathVariable Long id) {
        return ResponseEntity.ok(departmentDtoService.findByIdWithoutParent(id));
    }

    @GetMapping("/all/pageable")
    @Description("Получение всех департаментов постраничное")
    public ResponseEntity<List<DepartmentFindResponseDto>> findAllWithPageable(
            @RequestParam(defaultValue = "0") Integer limit,
            @RequestParam(defaultValue = "5") Integer offset
    ) {
        return ResponseEntity.ok(departmentDtoService.findAllWithPageable(limit, offset));
    }

    @GetMapping("/{id}/children")
    @Description("Получение дочерних департаментов по ID родительского")
    public ResponseEntity<List<DepartmentFindResponseDto>> findChildrenForDepartmentWithId(@PathVariable Long id) {
        return ResponseEntity.ok(departmentDtoService.findChildrenForDepartmentWithId(id));
    }

    @PutMapping("/{id}")
    @Description("Изменение департамента по ID")
    public ResponseEntity<DepartmentFindResponseDto> update(@RequestBody DepartmentRequestDto dto, @PathVariable Long id) {
        return ResponseEntity.ok(departmentDtoService.update(dto, id));
    }

    @DeleteMapping("/{id}/archive")
    @Description("Перевод в архив департамента по ID")
    public ResponseEntity<DepartmentFindResponseDto> setArchive(@PathVariable Long id) {
        return ResponseEntity.ok(departmentDtoService.setArchive(id));
    }
}
