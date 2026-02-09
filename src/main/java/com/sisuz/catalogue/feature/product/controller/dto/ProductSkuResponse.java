package com.sisuz.catalogue.feature.product.controller.dto;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

public record ProductSkuResponse(
        UUID id,
        UUID productId,
        UUID companyId,
        String code,
        String name,
        BigDecimal price,
        boolean sellable,
        boolean active,
        Map<String, Object> metadata
) {
}
