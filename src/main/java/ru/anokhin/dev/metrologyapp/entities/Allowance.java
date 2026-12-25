package ru.anokhin.dev.metrologyapp.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import ru.anokhin.dev.metrologyapp.entities.enums.AllowanceLevel;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Допуск к работе
 */
@Entity
@Table(name = "allowance")
@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"timeToGive", "timeToDeny"})
public class Allowance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @Column(name = "level")
    @Enumerated(value = EnumType.STRING)
    private AllowanceLevel level;   // Уровень допуска

    @Column(name = "time_to_give", updatable = false, nullable = false)
    private LocalDateTime timeToGive;   // время выдачи допуска

    @Column(name = "active")
    private boolean active;       // активен ли допуск

    @Column(name = "expiration")
    private LocalDate expiration;         // время дествия допуска

    @Column(name = "time_to_deny")
    private LocalDateTime timeToDeny;   // время отзыва допуска
}
