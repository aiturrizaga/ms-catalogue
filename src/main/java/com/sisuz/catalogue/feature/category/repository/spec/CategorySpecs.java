package com.sisuz.catalogue.feature.category.repository.spec;

import com.sisuz.catalogue.feature.category.entity.Category;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public final class CategorySpecs {

    private CategorySpecs() {
    }

    public static Specification<Category> withFilters(
            UUID companyId,
            Boolean active,
            String q,
            String name,
            Long parentId,
            String slug,
            String color
    ) {
        return Specification.allOf(
                companyEq(companyId),
                activeEq(active),
                qLike(q),
                nameLike(name),
                parentIdEq(parentId),
                slugEq(slug),
                colorEq(color)
        );
    }

    public static Specification<Category> companyEq(UUID companyId) {
        return (root, query, cb) -> {
            if (companyId == null) return cb.conjunction();
            return cb.equal(root.get("companyId"), companyId);
        };
    }

    public static Specification<Category> activeEq(Boolean active) {
        return (root, query, cb) -> active == null ? cb.conjunction() : cb.equal(root.get("active"), active);
    }

    public static Specification<Category> parentIdEq(Long parentId) {
        return (root, query, cb) -> {
            if (parentId == null) return cb.conjunction();
            return cb.equal(root.get("parent").get("id"), parentId);
        };
    }

    public static Specification<Category> nameLike(String value) {
        return (root, query, cb) -> {
            if (value == null || value.isBlank()) return cb.conjunction();
            String pattern = "%" + value.trim().toLowerCase() + "%";
            return cb.like(cb.lower(root.get("name")), pattern);
        };
    }

    public static Specification<Category> slugEq(String value) {
        return (root, query, cb) -> {
            if (value == null || value.isBlank()) return cb.conjunction();
            return cb.equal(cb.lower(root.get("slug")), value.trim().toLowerCase());
        };
    }

    public static Specification<Category> colorEq(String value) {
        return (root, query, cb) -> {
            if (value == null || value.isBlank()) return cb.conjunction();
            return cb.equal(cb.lower(root.get("color")), value.trim().toLowerCase());
        };
    }

    public static Specification<Category> qLike(String value) {
        return (root, query, cb) -> {
            if (value == null || value.isBlank()) return cb.conjunction();
            String pattern = "%" + value.trim().toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")), pattern),
                    cb.like(cb.lower(root.get("description")), pattern),
                    cb.like(cb.lower(root.get("slug")), pattern)
            );
        };
    }

    public static Specification<Category> idEq(Long id) {
        return (root, query, cb) -> id == null ? cb.conjunction() : cb.equal(root.get("id"), id);
    }
}
