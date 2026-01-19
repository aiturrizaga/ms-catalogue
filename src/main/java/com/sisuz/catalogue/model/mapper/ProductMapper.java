package com.sisuz.catalogue.model.mapper;

import com.sisuz.catalogue.entity.Product;
import com.sisuz.catalogue.entity.ProductCategory;
import com.sisuz.catalogue.entity.ProductSku;
import com.sisuz.catalogue.model.response.CategoryRefResponse;
import com.sisuz.catalogue.model.response.ProductResponse;
import com.sisuz.catalogue.model.response.ProductSkuResponse;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "categories", expression = "java(mapCategories(product.getProductCategories().stream().toList()))")
    @Mapping(target = "skus", expression = "java(mapSkus(product.getSkus().stream().toList()))")
    ProductResponse toResponse(Product product);

    @Named("toCategoryRef")
    @Mapping(target = "id", source = "category.id")
    @Mapping(target = "name", source = "category.name")
    CategoryRefResponse toCategoryRef(ProductCategory pc);

    @IterableMapping(qualifiedByName = "toCategoryRef")
    default List<CategoryRefResponse> mapCategories(List<ProductCategory> pcs) {
        if (pcs == null) return List.of();
        return pcs.stream()
                .sorted(Comparator.comparing(ProductMapper::safeUuid))
                .map(this::toCategoryRef)
                .toList();
    }

    private static UUID safeUuid(ProductCategory pc) {
        if (pc == null || pc.getCategory() == null || pc.getCategory().getId() == null) {
            return new UUID(Long.MAX_VALUE, Long.MAX_VALUE);
        }
        return pc.getCategory().getId();
    }

    @Named("toSkuResponse")
    @Mapping(target = "uomId", source = "uom.id")
    @Mapping(target = "uomName", source = "uom.name")
    @Mapping(target = "baseSkuId", source = "baseSku.id")
    ProductSkuResponse toSkuResponse(ProductSku sku);

    @IterableMapping(qualifiedByName = "toSkuResponse")
    default List<ProductSkuResponse> mapSkus(List<ProductSku> skus) {
        if (skus == null) return List.of();
        return skus.stream()
                .sorted(Comparator.comparing(ProductSku::getId, Comparator.nullsLast(Long::compareTo)))
                .map(this::toSkuResponse)
                .toList();
    }
}
