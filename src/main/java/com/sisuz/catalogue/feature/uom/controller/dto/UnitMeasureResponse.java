package com.sisuz.catalogue.feature.uom.controller.dto;

public record UnitMeasureResponse(
        Integer id,
        String category,
        String code,
        String name,
        String symbol,
        String description,
        Boolean isBaseUnit
) {
}
