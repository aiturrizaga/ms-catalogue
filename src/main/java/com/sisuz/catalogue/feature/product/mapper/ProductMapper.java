package com.sisuz.catalogue.feature.product.mapper;

import com.sisuz.catalogue.feature.currency.entity.Currency;
import com.sisuz.catalogue.feature.product.controller.dto.ProductSkuBaseResponse;
import com.sisuz.catalogue.feature.product.entity.ProductCategory;
import com.sisuz.catalogue.feature.product.controller.dto.ProductResponse;
import com.sisuz.catalogue.feature.product.entity.Product;
import com.sisuz.catalogue.feature.product.entity.ProductSku;
import com.sisuz.catalogue.feature.tax.entity.Tax;
import com.sisuz.catalogue.feature.uom.entity.UnitOfMeasure;
import org.mapstruct.*;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "currencyCode", expression = "java(currencyCode(entity.getCurrency()))")
    @Mapping(target = "uomId", expression = "java(uomId(entity.getUom()))")
    @Mapping(target = "uomName", expression = "java(uomName(entity.getUom()))")
    @Mapping(target = "uomSymbol", expression = "java(uomSymbol(entity.getUom()))")
    @Mapping(target = "taxId", expression = "java(taxId(entity.getTax()))")
    @Mapping(target = "taxName", expression = "java(taxName(entity.getTax()))")
    @Mapping(target = "categories", expression = "java(mapCategories(entity.getProductCategories()))")
    @Mapping(target = "sku", expression = "java(mapBaseSku(entity.getBaseSku()))")
    ProductResponse toResponse(Product entity);

    // ------- helpers -------
    default String currencyCode(Currency c) { return c == null ? null : c.getCode(); }

    default Integer uomId(UnitOfMeasure u) { return u == null ? null : u.getId(); }
    default String uomName(UnitOfMeasure u) { return u == null ? null : u.getName(); }
    default String uomSymbol(UnitOfMeasure u) { return u == null ? null : u.getSymbol(); }

    default Integer taxId(Tax t) { return t == null ? null : t.getId(); }
    default String taxName(Tax t) { return t == null ? null : t.getName(); }

    default List<ProductResponse.CategoryRef> mapCategories(Set<ProductCategory> pcs) {
        if (pcs == null || pcs.isEmpty()) return Collections.emptyList();

        return pcs.stream().map(pc -> {
            var c = pc.getCategory();
            Long parentId = (c != null && c.getParent() != null) ? c.getParent().getId() : null;
            return new ProductResponse.CategoryRef(c.getId(), c.getName(), parentId);
        }).toList();
    }

    default ProductSkuBaseResponse mapBaseSku(ProductSku sku) {
        if (sku == null) return null;
        return new ProductSkuBaseResponse(
                sku.getId(),
                sku.getCode(),
                sku.getName(),
                sku.getPrice(),
                sku.isSellable(),
                sku.isActive()
        );
    }

}
