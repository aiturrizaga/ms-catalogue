package com.sisuz.catalogue.feature.product.repository;

import com.sisuz.catalogue.feature.product.entity.Product;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID>, JpaSpecificationExecutor<Product> {

    @Override
    @EntityGraph(attributePaths = {
            "currency",
            "uom",
            "tax",
            "productCategories",
            "productCategories.category",
            "productCategories.category.parent"
    })
    Page<Product> findAll(Specification<Product> spec, @NonNull Pageable pageable);

    Optional<Product> findByIdAndCompanyId(UUID id, UUID companyId);
}
