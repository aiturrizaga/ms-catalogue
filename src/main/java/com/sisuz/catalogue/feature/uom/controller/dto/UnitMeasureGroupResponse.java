package com.sisuz.catalogue.feature.uom.controller.dto;

import java.util.List;

public record UnitMeasureGroupResponse(
        String category,
        List<UnitMeasureItemResponse> items
) {
}
