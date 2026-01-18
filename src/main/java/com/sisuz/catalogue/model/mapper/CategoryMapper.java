package com.sisuz.catalogue.model.mapper;

import com.sisuz.catalogue.entity.Category;
import com.sisuz.catalogue.model.request.CreateCategoryRequest;
import com.sisuz.catalogue.model.request.UpdateCategoryRequest;
import com.sisuz.catalogue.model.response.CategoryResponse;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "parentId", source = "parent.id")
    CategoryResponse toResponse(Category entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "productCategories", ignore = true)
    Category toEntity(CreateCategoryRequest req);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "productCategories", ignore = true)
    void updateEntity(UpdateCategoryRequest req, @MappingTarget Category entity);
}
