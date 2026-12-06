package ru.anokhin.dev.metrologyapp.service.dto;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.anokhin.dev.metrologyapp.dto.request.EmployeeRequestDto;
import ru.anokhin.dev.metrologyapp.dto.response.EmployeeResponseDto;
import ru.anokhin.dev.metrologyapp.entities.Department;
import ru.anokhin.dev.metrologyapp.entities.Employee;
import ru.anokhin.dev.metrologyapp.exception.employee.EmployeeEmailAlreadyExistException;
import ru.anokhin.dev.metrologyapp.exception.employee.EmployeeFactoryNumberAlreadyExistException;
import ru.anokhin.dev.metrologyapp.mapper.EmployeeMapper;
import ru.anokhin.dev.metrologyapp.service.EmployeeService;

import java.time.LocalDate;

@Service
@Transactional
public class EmployeeDtoService {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    public EmployeeDtoService(EmployeeService employeeService, EmployeeMapper employeeMapper) {
        this.employeeService = employeeService;
        this.employeeMapper = employeeMapper;
    }


    public EmployeeResponseDto save(EmployeeRequestDto dto) {
        return null;
    }
}
