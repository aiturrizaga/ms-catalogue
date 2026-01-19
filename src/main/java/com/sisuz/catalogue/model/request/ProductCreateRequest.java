package com.sisuz.catalogue.model.request;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;
import java.util.UUID;

public record ProductCreateRequest(
        @NotBlank @Size(max = 20) String code,
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 500) String description,

        @Size(max = 100) String brand,

        @NotBlank @Pattern(regexp = "^[A-Z]{3}$") String currencyCode,

        @NotNull @Min(1) Integer taxId,

        Integer unspsc,

        Boolean allowDiscount,
        Boolean allowPriceOverride,

        @Size(max = 10) String inventoryPolicy,
        Boolean trackLot,
        Boolean trackExpiry,

        JsonNode metadata,

        List<@NotNull UUID> categoryIds,

        @Valid List<ProductSkuUpsertRequest> skus
) {
}
