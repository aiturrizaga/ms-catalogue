package com.sisuz.catalogue.feature.category.service;

import com.sisuz.catalogue.feature.category.controller.dto.CategoryCreateRequest;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryFilter;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryResponse;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    CategoryResponse create(CategoryCreateRequest request);

    CategoryResponse update(Long id, CategoryUpdateRequest request);

    CategoryResponse getById(Long id);

    Page<CategoryResponse> getAll(CategoryFilter filter, Pageable pageable);

    CategoryResponse activate(Long id);

    CategoryResponse deactivate(Long id);
}
