package com.sisuz.catalogue.feature.product.controller.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductSkuBaseResponse(
        UUID id,
        String code,
        String name,
        BigDecimal price,
        boolean sellable,
        boolean active
) {
}
