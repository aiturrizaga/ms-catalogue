package com.sisuz.catalogue.feature.product.controller.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        UUID companyId,

        String name,
        String description,
        String type,
        String code,

        String currencyCode,
        BigDecimal price,

        Integer uomId,
        String uomName,
        String uomSymbol,

        Integer taxId,
        String taxName,

        boolean sellable,
        boolean active,

        Boolean trackInventory,
        Boolean trackLot,
        Boolean trackExpiry,
        Boolean allowDiscount,

        List<CategoryRef> categories,

        ProductSkuBaseResponse sku,

        Map<String, Object> metadata
) {
    public record CategoryRef(Long id, String name, Long parentId) {
    }
}
