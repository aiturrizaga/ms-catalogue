package com.sisuz.catalogue.model.response;

import lombok.*;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnitMeasureGroupedResponse {
    private String category;
    private List<UnitMeasureResponse> items;
}
