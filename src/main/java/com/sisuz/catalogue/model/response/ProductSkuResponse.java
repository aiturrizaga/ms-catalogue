package com.sisuz.catalogue.model.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSkuResponse {
    private Long id;
    private String skuCode;
    private String barcode;
    private String name;

    private Integer uomId;
    private String uomName;

    private BigDecimal salePrice;
    private BigDecimal costPrice;

    private Boolean isDefault;
    private Boolean isBaseUnit;

    private Long baseSkuId;
    private BigDecimal baseQty;

    private boolean active;
}
