package com.sisuz.catalogue.feature.uom.controller.dto;

public record UnitMeasureItemResponse(
        Integer id,
        String code,
        String name,
        String symbol,
        Boolean isBaseUnit
) {}
