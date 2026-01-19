package com.sisuz.catalogue.controller;

import com.sisuz.catalogue.common.api.ApiResponse;
import com.sisuz.catalogue.model.request.ProductCreateRequest;
import com.sisuz.catalogue.model.request.ProductUpdateRequest;
import com.sisuz.catalogue.model.response.ProductResponse;
import com.sisuz.catalogue.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/products")
public class ProductController {

    public static final String HEADER_COMPANY_ID = "Company-Id";

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProductResponse> create(
            @RequestHeader(HEADER_COMPANY_ID) UUID companyId,
            @Valid @RequestBody ProductCreateRequest request
    ) {
        return ApiResponse.success(productService.create(companyId, request));
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductResponse> get(
            @RequestHeader(HEADER_COMPANY_ID) UUID companyId,
            @PathVariable Long id
    ) {
        return ApiResponse.success(productService.get(companyId, id));
    }

    @GetMapping
    public ApiResponse<Page<ProductResponse>> list(
            @RequestHeader(HEADER_COMPANY_ID) UUID companyId,
            Pageable pageable
    ) {
        return ApiResponse.success(productService.list(companyId, pageable));
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductResponse> update(
            @RequestHeader(HEADER_COMPANY_ID) UUID companyId,
            @PathVariable Long id,
            @Valid @RequestBody ProductUpdateRequest request
    ) {
        return ApiResponse.success(productService.update(companyId, id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @RequestHeader(HEADER_COMPANY_ID) UUID companyId,
            @PathVariable Long id
    ) {
        productService.deactivate(companyId, id);
    }

}
