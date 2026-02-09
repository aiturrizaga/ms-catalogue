package com.sisuz.catalogue.feature.product.controller.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public record ProductUpdateRequest(
        @NotBlank @Size(max = 200)
        String name,

        @Size(max = 520)
        String description,

        @NotBlank @Size(max = 20)
        String type,

        @Size(max = 80)
        String code,

        @NotBlank @Size(max = 10)
        String currencyCode,

        @NotNull @DecimalMin("0.00")
        @Digits(integer = 10, fraction = 2)
        BigDecimal price,

        @NotNull @Positive
        Integer uomId,

        @Positive
        Integer taxId,

        @NotNull
        Boolean sellable,

        @NotNull
        Boolean trackInventory,

        @NotNull
        Boolean trackLot,

        @NotNull
        Boolean trackExpiry,

        @NotNull
        Boolean allowDiscount,

        List<@Positive Long> categoryIds,

        Map<String, Object> metadata
) {
}
