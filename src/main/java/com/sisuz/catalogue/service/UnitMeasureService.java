package com.sisuz.catalogue.service;

import com.sisuz.catalogue.model.response.UnitMeasureGroupedResponse;
import com.sisuz.catalogue.model.response.UnitMeasureResponse;

import java.util.List;

public interface UnitMeasureService {
    List<UnitMeasureResponse> findAll();

    UnitMeasureResponse findById(Integer id);

    List<UnitMeasureGroupedResponse> findAllGroupedByCategory();
}
