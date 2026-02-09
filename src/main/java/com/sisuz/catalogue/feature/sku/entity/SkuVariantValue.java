package com.sisuz.catalogue.feature.sku.entity;

import com.sisuz.catalogue.common.persistence.AuditingEntity;
import com.sisuz.catalogue.feature.variant.entity.VariantAttribute;
import com.sisuz.catalogue.feature.variant.entity.VariantAttributeValue;
import com.sisuz.catalogue.feature.product.entity.ProductSku;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Table(name = "sku_variant_value")
public class SkuVariantValue extends AuditingEntity {
    @EmbeddedId
    private SkuVariantValueId id;

    @MapsId("skuId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "sku_id", nullable = false)
    private ProductSku sku;

    @MapsId("attributeId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "attribute_id", nullable = false)
    private VariantAttribute attribute;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "value_id", nullable = false)
    private VariantAttributeValue value;

}