package com.sisuz.catalogue.model.response;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private UUID companyId;

    private String code;
    private String name;
    private String description;
    private String brand;

    private String currencyCode;
    private Integer taxId;
    private Integer unspsc;

    private Boolean allowDiscount;
    private Boolean allowPriceOverride;

    private String inventoryPolicy;
    private Boolean trackLot;
    private Boolean trackExpiry;

    private JsonNode metadata;

    private boolean active;

    private List<CategoryRefResponse> categories;
    private List<ProductSkuResponse> skus;
}
