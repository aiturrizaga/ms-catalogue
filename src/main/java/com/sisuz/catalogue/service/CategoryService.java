package com.sisuz.catalogue.service;

import com.sisuz.catalogue.model.request.CreateCategoryRequest;
import com.sisuz.catalogue.model.request.UpdateCategoryRequest;
import com.sisuz.catalogue.model.response.CategoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CategoryService {
    CategoryResponse create(CreateCategoryRequest req);

    CategoryResponse update(UUID companyId, UUID categoryId, UpdateCategoryRequest req);

    CategoryResponse get(UUID companyId, UUID categoryId);

    Page<CategoryResponse> list(UUID companyId, Boolean isActive, Pageable pageable);

    void delete(UUID companyId, UUID categoryId);
}
