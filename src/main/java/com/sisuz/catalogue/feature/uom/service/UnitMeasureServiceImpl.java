package com.sisuz.catalogue.feature.uom.service;

import com.sisuz.catalogue.feature.uom.controller.dto.UnitMeasureGroupResponse;
import com.sisuz.catalogue.feature.uom.controller.dto.UnitMeasureItemResponse;
import com.sisuz.catalogue.feature.uom.controller.dto.UnitMeasureResponse;
import com.sisuz.catalogue.feature.uom.entity.UnitOfMeasure;
import com.sisuz.catalogue.feature.uom.mapper.UnitMeasureMapper;
import com.sisuz.catalogue.feature.uom.repository.UnitMeasureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UnitMeasureServiceImpl implements UnitMeasureService {
    private final UnitMeasureRepository uomRepository;
    private final UnitMeasureMapper uomMapper;

    @Override
    @Transactional(readOnly = true)
    public List<UnitMeasureResponse> getAll() {
        return uomRepository.findAllByOrderByCategoryAscNameAsc()
                .stream()
                .map(uomMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnitMeasureGroupResponse> getGroupedByCategory() {
        List<UnitOfMeasure> list = uomRepository.findAllByOrderByCategoryAscNameAsc();

        Map<String, List<UnitMeasureItemResponse>> grouped = new LinkedHashMap<>();
        for (UnitOfMeasure u : list) {
            grouped.computeIfAbsent(u.getCategory(), k -> new ArrayList<>())
                    .add(uomMapper.toItem(u));
        }

        List<UnitMeasureGroupResponse> result = new ArrayList<>();
        for (var entry : grouped.entrySet()) {
            result.add(new UnitMeasureGroupResponse(entry.getKey(), entry.getValue()));
        }

        return result;
    }
}
