package com.sisuz.catalogue.feature.uom.controller;

import com.sisuz.catalogue.common.api.ApiResponse;
import com.sisuz.catalogue.feature.uom.controller.dto.UnitMeasureGroupResponse;
import com.sisuz.catalogue.feature.uom.controller.dto.UnitMeasureResponse;
import com.sisuz.catalogue.feature.uom.service.UnitMeasureService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/uom")
public class UnitMeasureController {

    private final UnitMeasureService uomService;

    @GetMapping("/all")
    public ApiResponse<List<UnitMeasureResponse>> getAll() {
        return ApiResponse.success(uomService.getAll());
    }

    @GetMapping("/grouped")
    public ApiResponse<List<UnitMeasureGroupResponse>> grouped() {
        return ApiResponse.success(uomService.getGroupedByCategory());
    }
}
