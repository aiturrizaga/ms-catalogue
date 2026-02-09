package com.sisuz.catalogue.feature.product.controller;

import com.sisuz.catalogue.common.api.ApiResponse;
import com.sisuz.catalogue.feature.product.controller.dto.ProductCreateRequest;
import com.sisuz.catalogue.feature.product.controller.dto.ProductFilter;
import com.sisuz.catalogue.feature.product.controller.dto.ProductResponse;
import com.sisuz.catalogue.feature.product.controller.dto.ProductUpdateRequest;
import com.sisuz.catalogue.feature.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/products")
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ApiResponse<ProductResponse> create(@RequestBody @Valid ProductCreateRequest request) {
        return ApiResponse.success(productService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductResponse> update(@PathVariable UUID id, @RequestBody @Valid ProductUpdateRequest request) {
        return ApiResponse.success(productService.update(id, request));
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductResponse> getById(@PathVariable UUID id) {
        return ApiResponse.success(productService.getById(id));
    }

    @GetMapping
    public ApiResponse<Page<ProductResponse>> getAll(Pageable pageable, @ModelAttribute ProductFilter filter) {
        return ApiResponse.success(productService.getAll(pageable, filter));
    }

    @PatchMapping("/{id}/activate")
    public ApiResponse<ProductResponse> activate(@PathVariable UUID id) {
        return ApiResponse.success("Product activated", productService.activate(id));
    }

    @PatchMapping("/{id}/deactivate")
    public ApiResponse<ProductResponse> deactivate(@PathVariable UUID id) {
        return ApiResponse.success("Product deactivated", productService.deactivate(id));
    }
}
