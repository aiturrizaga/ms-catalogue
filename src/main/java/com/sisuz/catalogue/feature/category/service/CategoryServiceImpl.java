package com.sisuz.catalogue.feature.category.service;

import com.sisuz.catalogue.common.exception.BusinessException;
import com.sisuz.catalogue.common.exception.NotFoundException;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryCreateRequest;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryFilter;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryResponse;
import com.sisuz.catalogue.feature.category.controller.dto.CategoryUpdateRequest;
import com.sisuz.catalogue.feature.category.entity.Category;
import com.sisuz.catalogue.feature.category.mapper.CategoryMapper;
import com.sisuz.catalogue.feature.category.repository.CategoryRepository;
import com.sisuz.catalogue.feature.category.repository.spec.CategorySpecs;
import com.sisuz.catalogue.security.context.ContextAwareService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl extends ContextAwareService implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse create(CategoryCreateRequest request) {
        UUID companyId = currentCompanyId();

        Category entity = categoryMapper.toEntity(request);
        entity.setCompanyId(companyId);
        entity.setParent(resolveParent(companyId, request.parentId(), null));

        return categoryMapper.toResponse(categoryRepository.save(entity));
    }

    @Override
    @Transactional
    public CategoryResponse update(Long id, CategoryUpdateRequest request) {
        UUID companyId = currentCompanyId();

        Category entity = getByIdOrThrow(companyId, id);

        categoryMapper.updateEntity(request, entity);
        entity.setParent(resolveParent(companyId, request.parentId(), id));

        return categoryMapper.toResponse(categoryRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getById(Long id) {
        UUID companyId = currentCompanyId();

        return categoryMapper.toResponse(getByIdOrThrow(companyId, id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoryResponse> getAll(CategoryFilter filter, Pageable pageable) {
        UUID companyId = currentCompanyId();

        Specification<Category> spec = CategorySpecs.withFilters(
                companyId,
                filter.active(),
                filter.q(),
                filter.name(),
                filter.parentId(),
                filter.slug(),
                filter.color()
        );

        return categoryRepository.findAll(spec, pageable).map(categoryMapper::toResponse);
    }

    @Override
    public CategoryResponse activate(Long id) {
        return setActive(id, true);
    }

    @Override
    public CategoryResponse deactivate(Long id) {
        return setActive(id, false);
    }

    private CategoryResponse setActive(Long id, boolean active) {
        UUID companyId = currentCompanyId();

        Category entity = getByIdOrThrow(companyId, id);

        if (entity.isActive() == active) {
            return categoryMapper.toResponse(entity);
        }

        entity.setActive(active);
        return categoryMapper.toResponse(categoryRepository.save(entity));
    }

    private Category getByIdOrThrow(UUID companyId, Long id) {
        return categoryRepository.findOne(
                        Specification.allOf(
                                CategorySpecs.companyEq(companyId),
                                CategorySpecs.idEq(id)
                        )
                )
                .orElseThrow(() -> NotFoundException.of("Category", id));
    }

    private Category resolveParent(UUID companyId, Long parentId, Long selfId) {
        if (parentId == null) return null;

        if (parentId.equals(selfId)) {
            throw new BusinessException(4201, "A category cannot be parent of itself");
        }

        return categoryRepository.findOne(
                        Specification.allOf(
                                CategorySpecs.companyEq(companyId),
                                CategorySpecs.idEq(parentId)
                        )
                )
                .orElseThrow(() -> NotFoundException.of("Category (parent)", parentId));
    }
}
