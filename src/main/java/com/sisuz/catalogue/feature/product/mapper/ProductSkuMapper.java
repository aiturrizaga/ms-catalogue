package com.sisuz.catalogue.feature.product.mapper;

import com.sisuz.catalogue.feature.product.controller.dto.ProductSkuResponse;
import com.sisuz.catalogue.feature.product.entity.Product;
import com.sisuz.catalogue.feature.product.entity.ProductSku;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProductSkuMapper {
    @BeanMapping(ignoreByDefault = true)
    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "companyId", source = "companyId"),
            @Mapping(target = "name", source = "name"),
            @Mapping(target = "price", source = "price"),
            @Mapping(target = "sellable", source = "sellable"),
            @Mapping(target = "active", source = "active"),
            @Mapping(target = "code", ignore = true),
            @Mapping(target = "metadata", ignore = true)
    })
    ProductSku createBaseSkuFromProduct(Product product);

    @BeanMapping(ignoreByDefault = true)
    @Mappings({
            @Mapping(target = "name", source = "name"),
            @Mapping(target = "price", source = "price"),
            @Mapping(target = "sellable", source = "sellable"),
            @Mapping(target = "active", source = "active"),
            @Mapping(target = "metadata", ignore = true),
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "companyId", ignore = true),
            @Mapping(target = "product", ignore = true),
            @Mapping(target = "code", ignore = true)
    })
    void syncBaseSkuFromProduct(Product product, @MappingTarget ProductSku sku);

    @Mapping(target = "productId", source = "product.id")
    ProductSkuResponse toResponse(ProductSku sku);
}
