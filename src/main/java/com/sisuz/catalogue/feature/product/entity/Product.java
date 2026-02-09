package com.sisuz.catalogue.feature.product.entity;

import com.sisuz.catalogue.feature.currency.entity.Currency;
import com.sisuz.catalogue.feature.tax.entity.Tax;
import com.sisuz.catalogue.common.persistence.AuditingEntity;
import com.sisuz.catalogue.feature.category.entity.Category;
import com.sisuz.catalogue.feature.sku.entity.SkuPackaging;
import com.sisuz.catalogue.feature.uom.entity.UnitOfMeasure;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.*;

@Getter
@Setter
@Entity
@Table(name = "product")
public class Product extends AuditingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @NotNull
    @Column(name = "company_id", nullable = false, columnDefinition = "uuid")
    private UUID companyId;

    @Size(max = 200)
    @NotNull
    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Size(max = 520)
    @Column(name = "description", length = 520)
    private String description;

    @Size(max = 20)
    @NotNull
    @Column(name = "type", nullable = false, length = 20)
    private String type;

    @Size(max = 80)
    @Column(name = "code", length = 80)
    private String code;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "currency_code", nullable = false)
    private Currency currency;

    @NotNull
    @ColumnDefault("0")
    @Column(name = "price", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "uom_id", nullable = false)
    private UnitOfMeasure uom;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "tax_id")
    private Tax tax;

    @NotNull
    @ColumnDefault("true")
    @Column(name = "is_sellable", nullable = false)
    private boolean sellable = true;

    @NotNull
    @ColumnDefault("true")
    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @NotNull
    @ColumnDefault("false")
    @Column(name = "track_inventory", nullable = false)
    private Boolean trackInventory;

    @NotNull
    @ColumnDefault("false")
    @Column(name = "track_lot", nullable = false)
    private Boolean trackLot;

    @NotNull
    @ColumnDefault("false")
    @Column(name = "track_expiry", nullable = false)
    private Boolean trackExpiry;

    @NotNull
    @ColumnDefault("true")
    @Column(name = "allow_discount", nullable = false)
    private Boolean allowDiscount;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "metadata")
    private Map<String, Object> metadata;

    @OneToMany(
            mappedBy = "product",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<ProductCategory> productCategories = new LinkedHashSet<>();

    @OneToMany
    @JoinColumn(name = "product_id")
    private Set<ProductModifierGroup> productModifierGroups = new LinkedHashSet<>();

    @OneToMany
    @JoinColumn(name = "product_id")
    private Set<ProductSku> productSkus = new LinkedHashSet<>();

    @OneToMany
    @JoinColumn(name = "product_id")
    private Set<ProductVariantAttribute> productVariantAttributes = new LinkedHashSet<>();

    @OneToMany
    @JoinColumn(name = "product_id")
    private Set<SkuPackaging> skuPackaging = new LinkedHashSet<>();

    @Transient
    private ProductSku baseSku;

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    public void markSellable(boolean value) {
        this.sellable = value;
    }

    public void setCategories(Set<Category> categories) {
        this.productCategories.clear();
        if (categories == null || categories.isEmpty()) return;

        for (var cat : categories) {
            ProductCategory pc = new ProductCategory();
            pc.setProduct(this);
            pc.setCategory(cat);
            this.productCategories.add(pc);
        }
    }

}