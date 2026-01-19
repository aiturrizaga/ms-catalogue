package com.sisuz.catalogue.service;

import com.sisuz.catalogue.model.request.ProductCreateRequest;
import com.sisuz.catalogue.model.request.ProductUpdateRequest;
import com.sisuz.catalogue.model.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ProductService {
    ProductResponse create(UUID companyId, ProductCreateRequest request);

    ProductResponse get(UUID companyId, Long id);

    Page<ProductResponse> list(UUID companyId, Pageable pageable);

    ProductResponse update(UUID companyId, Long id, ProductUpdateRequest request);

    void deactivate(UUID companyId, Long id);
}
