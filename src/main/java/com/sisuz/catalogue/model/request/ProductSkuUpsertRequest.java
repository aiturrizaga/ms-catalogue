package com.sisuz.catalogue.model.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProductSkuUpsertRequest(
        Long id,

        @Size(max = 50) String skuCode,
        @Size(max = 255) String barcode,

        @NotBlank @Size(max = 255) String name,

        @NotNull Integer uomId,

        @Digits(integer = 10, fraction = 2) BigDecimal salePrice,
        @Digits(integer = 10, fraction = 2) BigDecimal costPrice,

        @NotNull Boolean isDefault,

        Boolean isBaseUnit,

        Long baseSkuId,

        @Digits(integer = 10, fraction = 4) BigDecimal baseQty
) {}
