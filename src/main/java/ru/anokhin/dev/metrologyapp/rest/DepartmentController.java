package ru.anokhin.dev.metrologyapp.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.anokhin.dev.metrologyapp.dto.request.DepartmentRequestDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentFindResponseDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentSaveResponseDto;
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
    public ResponseEntity<DepartmentSaveResponseDto> create(@RequestBody DepartmentRequestDto dto) {
        return ResponseEntity.ok(departmentDtoService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentFindResponseDto> find(@PathVariable Long id) {
        return ResponseEntity.ok(departmentDtoService.findByIdWithoutParent(id));
    }

    @GetMapping("/{id}/children")
    public ResponseEntity<List<DepartmentFindResponseDto>> findChildrenForDepartmentWithId(@PathVariable Long id) {
        return ResponseEntity.ok(departmentDtoService.findChildrenForDepartmentWithId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentFindResponseDto> update(@RequestBody DepartmentRequestDto dto, @PathVariable Long id) {
        return ResponseEntity.ok(departmentDtoService.update(dto, id));
    }

    @DeleteMapping("/{id}/archive")
    public ResponseEntity<DepartmentFindResponseDto> setArchive(@PathVariable Long id) {
        return ResponseEntity.ok(departmentDtoService.setArchive(id));
    }
}
