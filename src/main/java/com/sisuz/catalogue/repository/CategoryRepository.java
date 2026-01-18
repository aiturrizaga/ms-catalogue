package com.sisuz.catalogue.repository;

import com.sisuz.catalogue.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    Optional<Category> findByIdAndCompanyId(UUID id, UUID companyId);

    boolean existsByCompanyIdAndSlug(UUID companyId, String slug);

    boolean existsByCompanyIdAndSlugAndIdNot(UUID companyId, String slug, UUID id);

    Page<Category> findByCompanyId(UUID companyId, Pageable pageable);

    Page<Category> findByCompanyIdAndActive(UUID companyId, Boolean isActive, Pageable pageable);
}
