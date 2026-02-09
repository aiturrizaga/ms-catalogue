package com.sisuz.catalogue.feature.category.controller.dto;

import jakarta.validation.constraints.*;

public record CategoryCreateRequest(
        @NotBlank
        @Size(max = 120)
        String name,

        @Size(max = 255)
        String description,

        @Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "color must be like #RRGGBB")
        String color,

        @Size(max = 255)
        String slug,

        @Min(0)
        Integer sortOrder,

        @Positive(message = "parentId must be a positive number")
        Long parentId
) {
}
