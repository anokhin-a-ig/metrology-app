package ru.anokhin.dev.metrologyapp.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import ru.anokhin.dev.metrologyapp.entities.enums.EmployeeStatus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employee")
@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"allowances", "certificates", "measurements"})
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //уникальный идентификатор

    @Column(name = "last_name")
    private String lastName;    // Фaмилия

    @Column(name = "middle_name")
    private String middleName; //Отчество

    @Column(name = "first_name")
    private String firstName; // Имя

    @Column(name = "email")
    private String email;    // электронная почта

    @Column(name = "factory_number")
    private String factoryNumber;    // табельный номер

    @Column(name = "date_of_employment", updatable = false, nullable = false)
    private LocalDate dateOfEmployment;// дата приёма на работу

    @Column(name = "dismissal_date")
    private LocalDate dismissalDate;    // дата увольнения

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;    // цех/отдел

    private String position;   // должность

    private String specialty;    // специальность

    @Column(name = "qualification_level")
    private String qualificationLevel;    // разряд/категория

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Allowance> allowances = new ArrayList<>();    // допуски

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Certificate> certificates = new ArrayList<>(); // сертификаты, которые выдал сотрудник

    @Column(name = "safety_training_date")
    private LocalDate safetyTrainingDate;    // дата обучения по охране труда

    @Enumerated(EnumType.STRING)
    private EmployeeStatus status;    // статус (на смене, в отпуске, на больничном)

    @OneToMany(mappedBy = "employeeOwner", fetch = FetchType.LAZY)
    private List<Measurement> measurements; // приборы, за которые отвечает работник
}
