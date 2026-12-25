package ru.anokhin.dev.metrologyapp.entities;



import jakarta.persistence.*;
import lombok.*;
import ru.anokhin.dev.metrologyapp.entities.enums.DepartmentType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "department")
@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"parent", "children"})
@ToString(exclude = {"parent", "children"})
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name; // наименование (например, "Цех №69", "Участок 1", "Лаборатория метрологии")

    @Column(name = "type", nullable = false)
    @Enumerated(EnumType.STRING)
    private DepartmentType type; // тип: factory (завод), workshop (цех), area (участок), lab (лаборатория)

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Department parent; // родительское подразделение

    // TODO children с CascadeType.ALL + parent — при удалении родителя удалятся дети, но parent в детях останется ссылкой на удалённый объект. Обычно для иерархий используют CascadeType.PERSIST/MERGE без REMOVE, либо orphanRemoval. Подумайте о семантике.
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Department> children = new ArrayList<>(); // дочерние подразделения

    @Column(name = "create_at", updatable = false, nullable = false)
    private LocalDateTime createAt;

    @Column(name = "archive")
    private boolean archive;

    @Column(name = "archive_at")
    private LocalDateTime archiveAt;

    @Column(name = "change_at")
    private LocalDateTime changeAt;
}
