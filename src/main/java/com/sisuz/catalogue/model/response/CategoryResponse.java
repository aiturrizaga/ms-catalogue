package com.sisuz.catalogue.model.response;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class CategoryResponse {
    private UUID id;
    private UUID parentId;
    private UUID companyId;
    private String name;
    private String description;
    private Integer sortOrder;
    private String color;
    private String slug;
    private boolean active;
}
