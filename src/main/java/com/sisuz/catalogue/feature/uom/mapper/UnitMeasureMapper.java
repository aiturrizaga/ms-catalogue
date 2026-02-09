package com.sisuz.catalogue.feature.uom.mapper;

import com.sisuz.catalogue.feature.uom.controller.dto.UnitMeasureItemResponse;
import com.sisuz.catalogue.feature.uom.controller.dto.UnitMeasureResponse;
import com.sisuz.catalogue.feature.uom.entity.UnitOfMeasure;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UnitMeasureMapper {
    UnitMeasureResponse toResponse(UnitOfMeasure entity);

    UnitMeasureItemResponse toItem(UnitOfMeasure entity);
}
