package com.sisuz.catalogue.repository;

import com.sisuz.catalogue.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByCompanyIdAndCode(UUID companyId, String code);

    Page<Product> findAllByCompanyId(UUID companyId, Pageable pageable);

    @EntityGraph(attributePaths = {
            "productCategories", "productCategories.category",
            "skus", "skus.uom", "skus.baseSku"
    })
    Optional<Product> findWithRelationsByIdAndCompanyId(Long id, UUID companyId);
}
