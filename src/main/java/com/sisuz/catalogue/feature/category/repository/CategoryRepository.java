package com.sisuz.catalogue.feature.category.repository;

import com.sisuz.catalogue.feature.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, Long>, JpaSpecificationExecutor<Category> {
    boolean existsByCompanyIdAndNameIgnoreCase(UUID companyId, String name);
}
