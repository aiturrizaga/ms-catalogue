package com.sisuz.catalogue.feature.category.mapper;

import com.sisuz.catalogue.feature.category.controller.dto.CategoryCreateRequest;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryResponse;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryUpdateRequest;
import com.sisuz.catalogue.feature.category.entity.Category;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "productCategories", ignore = true)
    @Mapping(target = "active", ignore = true)
    Category toEntity(CategoryCreateRequest req);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "active", ignore = true)
    void updateEntity(CategoryUpdateRequest req, @MappingTarget Category entity);

    @Mapping(target = "parentId", expression = "java(entity.getParent() != null ? entity.getParent().getId() : null)")
    CategoryResponse toResponse(Category entity);
}
