package com.sisuz.catalogue.model.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnitMeasureResponse {
    private Integer id;
    private String category;
    private String code;
    private String name;
    private String symbol;
    private String description;
    private Boolean isBaseUnit;
}
