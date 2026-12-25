package ru.anokhin.dev.metrologyapp.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import ru.anokhin.dev.metrologyapp.entities.enums.measurement.MeasurementStatus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "measurement")
@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"certificates", "departmentOwner", "employeeOwner"})
public class Measurement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // уникальный идентификатор

    @Column(name = "inventory_number")
    private String inventoryNumber; // инвентарный номер - внутренний номер на заводе

    @Column(name = "factory_number")
    private String factoryNumber; // заводской номер - серийный номер от производителя

    @Column(name = "name")
    private String name; // наименование - полное название прибора

    @Column(name = "type")
    private String type; // тип/модель - тип или модель СИ

    @Column(name = "manufacture_creator")
    private String manufactureCreator; // производитель - компания-изготовитель

    @Column(name = "range")
    private String range; // диапазон измерений - минимальное и максимальное значение

    @Column(name = "accuracy")
    private String accuracy; // класс точности/погрешность - метрологические характеристики

    @Column(name = "unit_of_measurement")
    private String unitOfMeasurement; // единица измерения - В, А, °C, Па и т.д.

    @Column(name = "resolution")
    private String resolution; // разрядность/разрешение - если применимо

    @OneToMany(mappedBy = "measurement", cascade = CascadeType.ALL)
    private List<Certificate> certificates = new ArrayList<>(); // номер свидетельства о поверке - документ подтверждающий поверку

    @Column(name = "last_verification_date")
    private LocalDate lastVerificationDate; // дата последней поверки - когда проводилась

    @Column(name = "next_verification_date")
    private LocalDate nextVerificationDate; //дата следующей поверки - срок действия поверки

    @Column(name = "calibration_interval")
    private Integer calibrationInterval; // межповерочный интервал - периодичность поверки (дни)

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private MeasurementStatus status; // статус - годен/не годен/на поверке/в ремонте

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_owner_id")
    private Department departmentOwner; // подразделение - где используется (цех, лаборатория)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_owner_id")
    private Employee employeeOwner; // ответственное лицо - кто отвечает за прибор

    @Column(name = "date_of_commissioning", updatable = false, nullable = false)
    private LocalDate dateOfCommissioning; // дата ввода в эксплуатацию

    @Column(name = "date_of_dismiss_commissioning")
    private LocalDate dateOfDismissCommissioning; // дата вывода из эксплуатации

    @Column(name = "note")
    private String note; // примечания - дополнительная информация
}
