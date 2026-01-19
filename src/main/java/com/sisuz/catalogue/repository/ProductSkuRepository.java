package com.sisuz.catalogue.repository;

import com.sisuz.catalogue.entity.ProductSku;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductSkuRepository extends JpaRepository<ProductSku, Long> {
}
