package ru.anokhin.dev.metrologyapp.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import ru.anokhin.dev.metrologyapp.entities.enums.certificate.VerificationKind;
import ru.anokhin.dev.metrologyapp.entities.enums.certificate.VerificationResult;
import ru.anokhin.dev.metrologyapp.entities.enums.certificate.VerificationType;

import java.time.LocalDate;

@Entity
@Table(name = "certificate")
@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"measurement"})
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //уникальный номер

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "measurement_id")
    private Measurement measurement; //прибор к которому выдан сертификат

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee; // сотрудник, выдавший сертификат

    @Column(name = "verification_type")
    @Enumerated(EnumType.STRING)
    private VerificationType type; // тип (калиброка, поверка, аттестация)

    @Column(name = "verification_method")
    @Enumerated(EnumType.STRING)
    private VerificationKind method; // метод (первичная, повторная, периодическая, внеочередная)

    @Column(name = "verification_result")
    @Enumerated(EnumType.STRING)
    private VerificationResult result; // PASSED, FAILED

    @Column(name = "time_to_give", updatable = false, nullable = false)
    private LocalDate timeToGive; // Дата выдачи

    @Column(name = "active")
    private boolean active; // действующий или нет

    @Column(name = "expiration")
    private LocalDate expiration; // время действия сертификата
}
