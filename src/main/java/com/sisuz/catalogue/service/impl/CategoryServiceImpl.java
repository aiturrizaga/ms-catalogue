package com.sisuz.catalogue.service.impl;

import com.sisuz.catalogue.entity.Category;
import com.sisuz.catalogue.exception.NotFoundException;
import com.sisuz.catalogue.model.mapper.CategoryMapper;
import com.sisuz.catalogue.model.request.CreateCategoryRequest;
import com.sisuz.catalogue.model.request.UpdateCategoryRequest;
import com.sisuz.catalogue.model.response.CategoryResponse;
import com.sisuz.catalogue.repository.CategoryRepository;
import com.sisuz.catalogue.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse create(CreateCategoryRequest req) {
        if (req.slug() != null && categoryRepository.existsByCompanyIdAndSlug(req.companyId(), req.slug())) {
            throw new IllegalStateException("Category slug already exists for this company");
        }

        Category entity = categoryMapper.toEntity(req);

        if (req.parentId() != null) {
            Category parent = categoryRepository.findById(req.parentId())
                    .orElseThrow(() -> NotFoundException.of("Category parent", req.parentId()));
            entity.setParent(parent);
        }

        Category saved = categoryRepository.save(entity);
        return categoryMapper.toResponse(saved);
    }

    @Override
    public CategoryResponse update(UUID companyId, UUID categoryId, UpdateCategoryRequest req) {
        Category entity = categoryRepository.findByIdAndCompanyId(categoryId, companyId)
                .orElseThrow(() -> NotFoundException.of("Category", categoryId));

        if (req.slug() != null && categoryRepository.existsByCompanyIdAndSlugAndIdNot(companyId, req.slug(), categoryId)) {
            throw new IllegalStateException("Category slug already exists for this company");
        }

        categoryMapper.updateEntity(req, entity);

        if (req.parentId() != null) {
            if (req.parentId().equals(categoryId)) {
                throw new IllegalStateException("Category cannot be its own parent");
            }
            Category parent = categoryRepository.findById(req.parentId())
                    .orElseThrow(() -> NotFoundException.of("Category parent", req.parentId()));
            entity.setParent(parent);
        }

        Category saved = categoryRepository.save(entity);
        return categoryMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse get(UUID companyId, UUID categoryId) {
        Category entity = categoryRepository.findByIdAndCompanyId(categoryId, companyId)
                .orElseThrow(() -> NotFoundException.of("Category", categoryId));
        return categoryMapper.toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoryResponse> list(UUID companyId, Boolean isActive, Pageable pageable) {
        Page<Category> page = isActive != null
                ? categoryRepository.findByCompanyIdAndActive(companyId, isActive, pageable)
                : categoryRepository.findByCompanyId(companyId, pageable);

        return page.map(categoryMapper::toResponse);
    }

    @Override
    public void delete(UUID companyId, UUID categoryId) {
        Category entity = categoryRepository.findByIdAndCompanyId(categoryId, companyId)
                .orElseThrow(() -> NotFoundException.of("Category", categoryId));
        entity.setActive(false);
        categoryRepository.save(entity);
    }
}
