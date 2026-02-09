package com.sisuz.catalogue.feature.category.controller.dto;

import java.util.UUID;

public record CategoryResponse(
        Long id,
        UUID companyId,
        Long parentId,
        String name,
        String description,
        String color,
        String slug,
        Integer sortOrder,
        boolean active
) {
}
