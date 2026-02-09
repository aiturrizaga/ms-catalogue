package com.sisuz.catalogue.feature.product.repository;

import com.sisuz.catalogue.feature.product.entity.ProductSku;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductSkuRepository extends JpaRepository<ProductSku, UUID> {
    Optional<ProductSku> findFirstByCompanyIdAndProductIdOrderByCreatedDateAsc(UUID companyId, UUID productId);

    List<ProductSku> findByCompanyIdAndProductIdInOrderByProductIdAscCreatedDateAsc(UUID companyId, List<UUID> productIds);

    boolean existsByCompanyIdAndCodeIgnoreCase(UUID companyId, String code);
}
