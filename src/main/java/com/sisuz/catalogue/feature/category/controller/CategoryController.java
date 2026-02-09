package com.sisuz.catalogue.feature.category.controller;

import com.sisuz.catalogue.common.api.ApiResponse;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryCreateRequest;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryFilter;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryResponse;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryUpdateRequest;
import com.sisuz.catalogue.feature.category.service.CategoryService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ApiResponse<CategoryResponse> create(@RequestBody @Valid CategoryCreateRequest request) {
        return ApiResponse.success(categoryService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<CategoryResponse> update(
            @PathVariable @Positive Long id,
            @RequestBody @Valid CategoryUpdateRequest request
    ) {
        return ApiResponse.success(categoryService.update(id, request));
    }

    @GetMapping("/{id}")
    public ApiResponse<CategoryResponse> getById(@PathVariable @Positive Long id) {
        return ApiResponse.success(categoryService.getById(id));
    }

    @GetMapping
    public ApiResponse<Page<CategoryResponse>> getAll(Pageable pageable, @ModelAttribute CategoryFilter filter) {
        return ApiResponse.success(categoryService.getAll(filter, pageable));
    }

    @PatchMapping("/{id}/activate")
    public ApiResponse<CategoryResponse> activate(@PathVariable @Positive Long id) {
        return ApiResponse.success("Category activated", categoryService.activate(id));
    }

    @PatchMapping("/{id}/deactivate")
    public ApiResponse<CategoryResponse> deactivate(@PathVariable @Positive Long id) {
        return ApiResponse.success("Category deactivated", categoryService.deactivate(id));
    }
}
