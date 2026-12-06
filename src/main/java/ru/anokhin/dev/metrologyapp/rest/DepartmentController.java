package ru.anokhin.dev.metrologyapp.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.anokhin.dev.metrologyapp.dto.request.DepartmentRequestDto;
import ru.anokhin.dev.metrologyapp.dto.response.DepartmentResponseDto;
import ru.anokhin.dev.metrologyapp.service.dto.DepartmentDtoService;

@RestController
@RequestMapping("/api/v1/department")
public class DepartmentController {

    private final DepartmentDtoService departmentDtoService;

    public DepartmentController(DepartmentDtoService service) {
        this.departmentDtoService = service;
    }


    @PostMapping("/new")
    public ResponseEntity<DepartmentResponseDto> create(@RequestBody DepartmentRequestDto dto) {
        return ResponseEntity.ok(departmentDtoService.create(dto));
    }
}
