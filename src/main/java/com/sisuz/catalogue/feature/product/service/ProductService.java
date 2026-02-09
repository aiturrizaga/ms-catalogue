package com.sisuz.catalogue.feature.product.service;

import com.sisuz.catalogue.feature.product.controller.dto.ProductCreateRequest;
import com.sisuz.catalogue.feature.product.controller.dto.ProductFilter;
import com.sisuz.catalogue.feature.product.controller.dto.ProductResponse;
import com.sisuz.catalogue.feature.product.controller.dto.ProductUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ProductService {
    ProductResponse create(ProductCreateRequest request);

    ProductResponse update(UUID id, ProductUpdateRequest request);

    ProductResponse getById(UUID id);

    Page<ProductResponse> getAll(Pageable pageable, ProductFilter filter);

    ProductResponse activate(UUID id);

    ProductResponse deactivate(UUID id);
}
