package com.sisuz.catalogue.entity;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
        name = "product",
        uniqueConstraints = {
                @UniqueConstraint(name = "product_uq_company_code", columnNames = {"company_id", "code"})
        },
        indexes = {
                @Index(name = "product_ix_company", columnList = "company_id"),
                @Index(name = "product_ix_code", columnList = "code"),
                @Index(name = "product_ix_tax", columnList = "tax_id"),
                @Index(name = "product_ix_active", columnList = "is_active")
        }
)
@Check(constraints = "currency_code ~ '^[A-Z]{3}$'")
@Check(constraints = "inventory_policy IS NULL OR inventory_policy IN ('NONE','TRACK')")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "company_id", nullable = false, columnDefinition = "uuid")
    private UUID companyId;

    @NotBlank
    @Size(max = 20)
    @Column(name = "code", nullable = false, length = 20)
    private String code;

    @NotBlank
    @Size(max = 255)
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @NotBlank
    @Size(max = 500)
    @Column(name = "description", nullable = false, length = 500)
    private String description;

    @Size(max = 100)
    @Column(name = "brand", length = 100)
    private String brand;

    @NotBlank
    @Pattern(regexp = "^[A-Z]{3}$")
    @Column(name = "currency_code", nullable = false, length = 3, columnDefinition = "char(3)")
    private String currencyCode;

    @NotNull
    @Min(1)
    @Column(name = "tax_id", nullable = false)
    private Integer taxId;

    @Column(name = "unspsc")
    private Integer unspsc;

    @Column(name = "allow_discount")
    private Boolean allowDiscount;

    @Column(name = "allow_price_override")
    private Boolean allowPriceOverride;

    @Size(max = 10)
    @Column(name = "inventory_policy", length = 10)
    private String inventoryPolicy;

    @Column(name = "track_lot")
    private Boolean trackLot = Boolean.FALSE;

    @Column(name = "track_expiry")
    private Boolean trackExpiry = Boolean.FALSE;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "metadata", columnDefinition = "jsonb")
    private JsonNode metadata;

    @Builder.Default
    @NotNull
    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @OneToMany(
            mappedBy = "product",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private Set<ProductCategory> productCategories = new HashSet<>();

    @OneToMany(
            mappedBy = "product",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private Set<ProductSku> skus = new HashSet<>();

    public void addCategory(Category category) {
        if (category == null) return;

        boolean exists = productCategories.stream()
                .anyMatch(pc ->
                        pc.getCategory() != null
                                && pc.getCategory().getId() != null
                                && pc.getCategory().getId().equals(category.getId())
                );

        if (exists) return;

        productCategories.add(
                ProductCategory.builder()
                        .product(this)
                        .category(category)
                        .build()
        );
    }

    public void removeCategory(Category category) {
        if (category == null) return;

        productCategories.removeIf(pc ->
                pc.getCategory() != null
                        && pc.getCategory().getId() != null
                        && pc.getCategory().getId().equals(category.getId())
        );
    }

    public void addSku(ProductSku sku) {
        if (sku == null) return;
        sku.setProduct(this);
        skus.add(sku);
    }

    public void removeSku(ProductSku sku) {
        if (sku == null) return;
        skus.remove(sku);
        sku.setProduct(null);
    }
}
