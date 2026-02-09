package com.sisuz.catalogue.feature.category.controller.dto;

public record CategoryFilter(
        Boolean active,
        String q,
        String name,
        Long parentId,
        String slug,
        String color
) {
}
