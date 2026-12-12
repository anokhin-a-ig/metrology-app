package ru.anokhin.dev.metrologyapp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentAlreadyExistException;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentNotFoundException;
import ru.anokhin.dev.metrologyapp.exception.employee.EmployeeEmailAlreadyExistException;
import ru.anokhin.dev.metrologyapp.exception.employee.EmployeeFactoryNumberAlreadyExistException;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
        return badRequest(ex.getMessage());
    }


    // ==================== DEPARTMENT EXCEPTION HANDLERS ====================
    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handlerDepartmentNotFoundException(DepartmentNotFoundException ex) {
        return badRequest(ex.getMessage());
    }

    @ExceptionHandler(DepartmentAlreadyExistException.class)
    public ResponseEntity<Map<String, Object>> handlerDepartmentAlreadyExistException(DepartmentAlreadyExistException ex) {
        return badRequest(ex.getMessage());
    }


    // ==================== EMPLOYEE EXCEPTION HANDLERS ====================
    @ExceptionHandler(EmployeeEmailAlreadyExistException.class)
    public ResponseEntity<Map<String, Object>> handleEmployeeEmailAlreadyExist(EmployeeEmailAlreadyExistException ex) {
        return buildResponse(HttpStatus.CONFLICT, 409, ex.getMessage());
    }

    @ExceptionHandler(EmployeeFactoryNumberAlreadyExistException.class)
    public ResponseEntity<Map<String, Object>> handleEmployeeFactoryNumberAlreadyExist(EmployeeFactoryNumberAlreadyExistException ex) {
        return buildResponse(HttpStatus.CONFLICT, 409, ex.getMessage());
    }


    // ==================== PRIVATE METHODS ====================
    private ResponseEntity<Map<String, Object>> badRequest(String message) {
        return buildResponse(HttpStatus.BAD_REQUEST, 400, message);
    }

    private ResponseEntity<Map<String, Object>> buildResponse(HttpStatus status, int statusCode, String message) {
        return ResponseEntity
                .status(status)
                .body(Map.of(
                        "message", message,
                        "status", statusCode,
                        "timestamp", LocalDateTime.now()
                ));
    }

}
