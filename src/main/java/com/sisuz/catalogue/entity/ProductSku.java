package com.sisuz.catalogue.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(
        name = "product_sku",
        uniqueConstraints = {
                @UniqueConstraint(name = "product_sku_uq_product_sku_code", columnNames = {"product_id", "sku_code"}),
                @UniqueConstraint(name = "product_sku_uq_barcode", columnNames = {"barcode"})
        },
        indexes = {
                @Index(name = "product_sku_ix_product", columnList = "product_id"),
                @Index(name = "product_sku_ix_uom", columnList = "uom_id"),
                @Index(name = "product_sku_ix_default", columnList = "is_default"),
                @Index(name = "product_sku_ix_active", columnList = "is_active")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductSku extends AuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "product_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "product_sku_product")
    )
    private Product product;

    @Size(max = 50)
    @Column(name = "sku_code", length = 50)
    private String skuCode;

    @Size(max = 255)
    @Column(name = "barcode", length = 255)
    private String barcode;

    @NotBlank
    @Size(max = 255)
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "uom_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "product_sku_unit_of_measure")
    )
    private UnitMeasure uom;

    @Digits(integer = 10, fraction = 2)
    @Column(name = "sale_price", precision = 12, scale = 2)
    private BigDecimal salePrice;

    @Digits(integer = 10, fraction = 2)
    @Column(name = "cost_price", precision = 12, scale = 2)
    private BigDecimal costPrice;

    @NotNull
    @Column(name = "is_default", nullable = false)
    private Boolean isDefault;

    @NotNull
    @Builder.Default
    @Column(name = "is_base_unit", nullable = false)
    private Boolean isBaseUnit = Boolean.FALSE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "base_sku_id")
    private ProductSku baseSku;

    @Digits(integer = 10, fraction = 4)
    @Column(name = "base_qty", precision = 14, scale = 4)
    private BigDecimal baseQty;

    @Builder.Default
    @NotNull
    @Column(name = "is_active", nullable = false)
    private boolean active = true;

}
