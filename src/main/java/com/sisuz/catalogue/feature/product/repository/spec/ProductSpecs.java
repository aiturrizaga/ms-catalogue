package com.sisuz.catalogue.feature.product.repository.spec;

import com.sisuz.catalogue.feature.product.entity.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.UUID;

public final class ProductSpecs {
    private ProductSpecs() {
    }

    public static Specification<Product> withFilters(
            UUID companyId,
            Boolean active,
            Boolean sellable,
            String type,
            String q,
            Long categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice
    ) {
        return Specification.allOf(
                companyEq(companyId),
                activeEq(active),
                sellableEq(sellable),
                typeEq(type),
                qLike(q),
                categoryEq(categoryId),
                priceGte(minPrice),
                priceLte(maxPrice)
        );
    }

    public static Specification<Product> companyEq(UUID companyId) {
        return (root, query, cb) -> companyId == null ? cb.conjunction() : cb.equal(root.get("companyId"), companyId);
    }

    public static Specification<Product> idEq(UUID id) {
        return (root, query, cb) -> id == null ? cb.conjunction() : cb.equal(root.get("id"), id);
    }

    public static Specification<Product> activeEq(Boolean value) {
        return (root, query, cb) -> value == null ? cb.conjunction() : cb.equal(root.get("active"), value);
    }

    public static Specification<Product> sellableEq(Boolean value) {
        return (root, query, cb) -> value == null ? cb.conjunction() : cb.equal(root.get("sellable"), value);
    }

    public static Specification<Product> typeEq(String value) {
        return (root, query, cb) -> {
            if (value == null || value.isBlank()) return cb.conjunction();
            return cb.equal(cb.lower(root.get("type")), value.trim().toLowerCase());
        };
    }

    public static Specification<Product> qLike(String value) {
        return (root, query, cb) -> {
            if (value == null || value.isBlank()) return cb.conjunction();
            String p = "%" + value.trim().toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")), p),
                    cb.like(cb.lower(root.get("description")), p),
                    cb.like(cb.lower(root.get("code")), p)
            );
        };
    }

    public static Specification<Product> categoryEq(Long categoryId) {
        return (root, query, cb) -> {
            if (categoryId == null) return cb.conjunction();
            query.distinct(true);
            var pc = root.join("productCategories");
            var cat = pc.join("category");
            return cb.equal(cat.get("id"), categoryId);
        };
    }

    public static Specification<Product> priceGte(BigDecimal min) {
        return (root, query, cb) -> min == null ? cb.conjunction() : cb.greaterThanOrEqualTo(root.get("price"), min);
    }

    public static Specification<Product> priceLte(BigDecimal max) {
        return (root, query, cb) -> max == null ? cb.conjunction() : cb.lessThanOrEqualTo(root.get("price"), max);
    }
}
