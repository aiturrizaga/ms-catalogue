package com.sisuz.catalogue.feature.category.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sisuz.catalogue.common.persistence.AuditingEntity;
import com.sisuz.catalogue.feature.product.entity.ProductCategory;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.*;

@Getter
@Setter
@Entity
@Table(name = "category")
public class Category extends AuditingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @NotNull
    @Column(name = "company_id", nullable = false, columnDefinition = "uuid")
    private UUID companyId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "parent_id")
    private Category parent;

    @Size(max = 120)
    @NotNull
    @Column(name = "name", nullable = false, length = 120)
    private String name;

    @Size(max = 255)
    @Column(name = "description")
    private String description;

    @Size(max = 7)
    @Column(name = "color", length = 7)
    private String color;

    @Size(max = 255)
    @Column(name = "slug")
    private String slug;

    @ColumnDefault("0")
    @Column(name = "sort_order")
    private Integer sortOrder;

    @NotNull
    @ColumnDefault("true")
    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @OneToMany(mappedBy = "category")
    private Set<ProductCategory> productCategories = new LinkedHashSet<>();

}