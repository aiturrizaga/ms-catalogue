package com.sisuz.catalogue.model.mapper;

import com.sisuz.catalogue.entity.UnitMeasure;
import com.sisuz.catalogue.model.response.UnitMeasureResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UnitMeasureMapper {
    UnitMeasureResponse toResponse(UnitMeasure entity);
    List<UnitMeasureResponse> toResponseList(List<UnitMeasure> entities);
}
