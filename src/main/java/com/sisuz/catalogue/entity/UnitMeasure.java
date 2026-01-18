package com.sisuz.catalogue.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "unit_of_measure",
        uniqueConstraints = {
                // Recomendado: evitar duplicados dentro de una categoría
                @UniqueConstraint(name = "uom_uq_category_code", columnNames = {"category", "code"})
        },
        indexes = {
                @Index(name = "uom_ix_category", columnList = "category"),
                @Index(name = "uom_ix_code", columnList = "code"),
                @Index(name = "uom_ix_is_base", columnList = "is_base_unit")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnitMeasure extends AuditingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @NotBlank
    @Size(max = 50)
    @Column(name = "category", nullable = false, length = 50)
    private String category;

    @NotBlank
    @Size(max = 20)
    @Column(name = "code", nullable = false, length = 20)
    private String code;

    @NotBlank
    @Size(max = 50)
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @NotBlank
    @Size(max = 10)
    @Column(name = "symbol", nullable = false, length = 10)
    private String symbol;

    @Size(max = 255)
    @Column(name = "description", length = 255)
    private String description;

    @NotNull
    @Column(name = "is_base_unit", nullable = false)
    private Boolean isBaseUnit;
}
