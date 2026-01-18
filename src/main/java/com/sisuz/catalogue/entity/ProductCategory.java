package com.sisuz.catalogue.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
        name = "product_category",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "product_category_uq_product_category",
                        columnNames = {"product_id", "category_id"}
                )
        },
        indexes = {
                @Index(name = "product_category_ix_product", columnList = "product_id"),
                @Index(name = "product_category_ix_category", columnList = "category_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "product_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "product_category_product")
    )
    private Product product;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "category_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "product_category_category")
    )
    private Category category;
}
