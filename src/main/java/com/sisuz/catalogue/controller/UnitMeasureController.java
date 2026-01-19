package com.sisuz.catalogue.controller;

import com.sisuz.catalogue.common.api.ApiResponse;
import com.sisuz.catalogue.model.response.UnitMeasureGroupedResponse;
import com.sisuz.catalogue.model.response.UnitMeasureResponse;
import com.sisuz.catalogue.service.UnitMeasureService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/unit-measures")
public class UnitMeasureController {

    private final UnitMeasureService service;

    @GetMapping
    public ApiResponse<List<UnitMeasureResponse>> getAll() {
        return ApiResponse.success(service.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<UnitMeasureResponse> getById(@PathVariable Integer id) {
        return ApiResponse.success(service.findById(id));
    }

    @GetMapping("/grouped")
    public ApiResponse<List<UnitMeasureGroupedResponse>> getAllGrouped() {
        return ApiResponse.success(service.findAllGroupedByCategory());
    }
}
