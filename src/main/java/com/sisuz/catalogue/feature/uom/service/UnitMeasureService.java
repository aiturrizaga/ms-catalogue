package com.sisuz.catalogue.feature.uom.service;

import com.sisuz.catalogue.feature.uom.controller.dto.UnitMeasureGroupResponse;
import com.sisuz.catalogue.feature.uom.controller.dto.UnitMeasureResponse;

import java.util.List;

public interface UnitMeasureService {
    List<UnitMeasureResponse> getAll();

    List<UnitMeasureGroupResponse> getGroupedByCategory();
}
