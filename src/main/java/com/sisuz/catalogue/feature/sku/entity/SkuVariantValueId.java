package com.sisuz.catalogue.feature.sku.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class SkuVariantValueId implements Serializable {
    @Serial
    private static final long serialVersionUID = -8192743501922807314L;

    @NotNull
    @Column(name = "sku_id", nullable = false)
    private UUID skuId;

    @NotNull
    @Column(name = "attribute_id", nullable = false)
    private Long attributeId;

}