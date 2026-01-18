package com.sisuz.catalogue.model.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateCategoryRequest(
        UUID parentId,

        @NotNull UUID companyId,

        @NotNull @Size(max = 250) String name,

        @Size(max = 255) String description,

        Integer sortOrder,

        @Pattern(
                regexp = "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$",
                message = "Color must be a valid HEX value (#RGB or #RRGGBB)"
        )
        @Size(max = 7) String color,

        @Size(max = 250) String slug
) {
}
