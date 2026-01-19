package com.sisuz.catalogue.service.impl;

import com.sisuz.catalogue.model.mapper.UnitMeasureMapper;
import com.sisuz.catalogue.model.response.UnitMeasureGroupedResponse;
import com.sisuz.catalogue.model.response.UnitMeasureResponse;
import com.sisuz.catalogue.repository.UnitMeasureRepository;
import com.sisuz.catalogue.service.UnitMeasureService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UnitMeasureServiceImpl implements UnitMeasureService {

    private final UnitMeasureRepository repository;
    private final UnitMeasureMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<UnitMeasureResponse> findAll() {
        return mapper.toResponseList(repository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public UnitMeasureResponse findById(Integer id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Unidad de medida no encontrada con ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnitMeasureGroupedResponse> findAllGroupedByCategory() {
        List<UnitMeasureResponse> allSubstances = findAll();

        return allSubstances.stream()
                .collect(Collectors.groupingBy(UnitMeasureResponse::getCategory))
                .entrySet().stream()
                .map(entry -> UnitMeasureGroupedResponse.builder()
                        .category(entry.getKey())
                        .items(entry.getValue())
                        .build())
                .collect(Collectors.toList());
    }
}
