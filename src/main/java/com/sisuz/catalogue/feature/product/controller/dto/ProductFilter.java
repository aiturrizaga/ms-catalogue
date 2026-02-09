package com.sisuz.catalogue.feature.product.controller.dto;

import java.math.BigDecimal;

public record ProductFilter(
        Boolean active,
        Boolean sellable,
        String type,
        String q,
        Long categoryId,
        BigDecimal minPrice,
        BigDecimal maxPrice
) {
}
