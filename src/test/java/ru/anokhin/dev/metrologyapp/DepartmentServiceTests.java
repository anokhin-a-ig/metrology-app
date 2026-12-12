package ru.anokhin.dev.metrologyapp;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.TestComponent;
import ru.anokhin.dev.metrologyapp.entities.Department;
import ru.anokhin.dev.metrologyapp.entities.enums.DepartmentType;
import ru.anokhin.dev.metrologyapp.exception.department.DepartmentAlreadyExistException;
import ru.anokhin.dev.metrologyapp.repository.DepartmentRepository;
import ru.anokhin.dev.metrologyapp.service.DepartmentService;

import static org.hamcrest.Matchers.any;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTests {

    @Mock
    private DepartmentRepository repository;

    @InjectMocks
    private DepartmentService service;

    @BeforeEach
    public void before() {

    }

    @Test
    void testCreate_throwExceptionWhenNameAlreadyExists() {
        Department department = new Department();
        department.setId(1L);
        department.setName("test1");
        department.setType(DepartmentType.FACTORY);
        department.setParent(null);
        department.setArchive(false);

        Mockito.when(repository.existsByName("test1")).thenReturn(true);

        // Проверка, что имя существует и выдается исключение
        DepartmentAlreadyExistException exception = Assertions.assertThrows(
                DepartmentAlreadyExistException.class,
                () -> service.create(department));
        Assertions.assertEquals("департамент с name:test1 уже существует", exception.getMessage());

        //Проверка, что метод save репозитория не вызывался
        Mockito.verify(repository, Mockito.never()).save(Mockito.any(Department.class));
        // Вызов репозитория был единожды
        Mockito.verify(repository, Mockito.atMostOnce()).existsByName(Mockito.any());
    }

}
