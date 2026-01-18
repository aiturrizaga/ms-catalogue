package com.sisuz.catalogue.controller;

import com.sisuz.catalogue.common.api.ApiResponse;
import com.sisuz.catalogue.model.request.CreateCategoryRequest;
import com.sisuz.catalogue.model.request.UpdateCategoryRequest;
import com.sisuz.catalogue.model.response.CategoryResponse;
import com.sisuz.catalogue.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "*")
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/categories")
public class CategoryController {

    private static final String COMPANY_HEADER = "Company-ID";
    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> create(@Valid @RequestBody CreateCategoryRequest req) {
        CategoryResponse data = categoryService.create(req);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Category created", data));
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<ApiResponse<CategoryResponse>> get(
            @RequestHeader(COMPANY_HEADER) UUID companyId,
            @PathVariable UUID categoryId
    ) {
        CategoryResponse data = categoryService.get(companyId, categoryId);
        return ResponseEntity.ok(ApiResponse.success(data));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CategoryResponse>>> list(
            @RequestHeader(COMPANY_HEADER) UUID companyId,
            @RequestParam(name = "isActive", required = false) Boolean isActive,
            Pageable pageable
    ) {
        Page<CategoryResponse> data = categoryService.list(companyId, isActive, pageable);
        return ResponseEntity.ok(ApiResponse.success(data));
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<ApiResponse<CategoryResponse>> update(
            @RequestHeader(COMPANY_HEADER) UUID companyId,
            @PathVariable UUID categoryId,
            @Valid @RequestBody UpdateCategoryRequest req
    ) {
        CategoryResponse data = categoryService.update(companyId, categoryId, req);
        return ResponseEntity.ok(ApiResponse.success("Category updated", data));
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<ApiResponse<Object>> delete(
            @RequestHeader(COMPANY_HEADER) UUID companyId,
            @PathVariable UUID categoryId
    ) {
        categoryService.delete(companyId, categoryId);
        return ResponseEntity.ok(ApiResponse.success("Category deleted", null));
    }
}
