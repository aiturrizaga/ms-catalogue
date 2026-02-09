package com.sisuz.catalogue.feature.product.service;

import com.sisuz.catalogue.common.exception.BusinessException;
import com.sisuz.catalogue.common.exception.NotFoundException;
import com.sisuz.catalogue.feature.category.entity.Category;
import com.sisuz.catalogue.feature.category.repository.CategoryRepository;
import com.sisuz.catalogue.feature.currency.entity.Currency;
import com.sisuz.catalogue.feature.currency.repository.CurrencyRepository;
import com.sisuz.catalogue.feature.product.controller.dto.*;
import com.sisuz.catalogue.feature.product.entity.Product;
import com.sisuz.catalogue.feature.product.entity.ProductSku;
import com.sisuz.catalogue.feature.product.mapper.ProductMapper;
import com.sisuz.catalogue.feature.product.repository.ProductRepository;
import com.sisuz.catalogue.feature.product.repository.ProductSkuRepository;
import com.sisuz.catalogue.feature.product.repository.spec.ProductSpecs;
import com.sisuz.catalogue.feature.tax.entity.Tax;
import com.sisuz.catalogue.feature.tax.repository.TaxRepository;
import com.sisuz.catalogue.feature.uom.entity.UnitOfMeasure;
import com.sisuz.catalogue.feature.uom.repository.UnitMeasureRepository;
import com.sisuz.catalogue.security.context.ContextAwareService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl extends ContextAwareService implements ProductService {

    private final ProductRepository productRepository;
    private final ProductSkuRepository skuRepository;

    private final CategoryRepository categoryRepository;
    private final UnitMeasureRepository uomRepository;
    private final CurrencyRepository currencyRepository;
    private final TaxRepository taxRepository;

    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ProductResponse create(ProductCreateRequest request) {
        UUID companyId = currentCompanyId();

        Product product = new Product();
        product.setCompanyId(companyId);

        applyRequest(product, request);

        product.setCurrency(resolveCurrency(request.currencyCode()));
        product.setUom(resolveUom(request.uomId()));
        product.setTax(resolveTaxOrNull(request.taxId()));

        product.setCategories(resolveCategories(companyId, request.categoryIds()));

        Product saved = productRepository.save(product);

        ProductSku baseSku = ensureBaseSku(companyId, saved);
        saved.setBaseSku(baseSku);

        return productMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public ProductResponse update(UUID id, ProductUpdateRequest request) {
        UUID companyId = currentCompanyId();

        Product product = getByIdOrThrow(companyId, id);

        applyRequest(product, request);

        product.setCurrency(resolveCurrency(request.currencyCode()));
        product.setUom(resolveUom(request.uomId()));
        product.setTax(resolveTaxOrNull(request.taxId()));

        product.setCategories(resolveCategories(companyId, request.categoryIds()));

        Product saved = productRepository.save(product);

        ProductSku baseSku = getBaseSkuOrThrow(companyId, saved.getId());
        syncBaseSkuFromProduct(companyId, saved, baseSku);
        saved.setBaseSku(baseSku);

        return productMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getById(UUID id) {
        UUID companyId = currentCompanyId();

        Product product = getByIdOrThrow(companyId, id);

        ProductSku sku = skuRepository.findFirstByCompanyIdAndProductIdOrderByCreatedDateAsc(companyId, product.getId())
                .orElse(null);

        product.setBaseSku(sku);

        return productMapper.toResponse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponse> getAll(Pageable pageable, ProductFilter filter) {
        UUID companyId = currentCompanyId();

        Specification<Product> spec = ProductSpecs.withFilters(
                companyId,
                filter.active(),
                filter.sellable(),
                filter.type(),
                filter.q(),
                filter.categoryId(),
                filter.minPrice(),
                filter.maxPrice()
        );

        Page<Product> page = productRepository.findAll(spec, pageable);

        List<UUID> productIds = page.getContent().stream().map(Product::getId).toList();

        Map<UUID, ProductSku> baseSkuByProduct = fetchBaseSkus(companyId, productIds);

        return page.map(p -> {
            p.setBaseSku(baseSkuByProduct.get(p.getId()));
            return productMapper.toResponse(p);
        });
    }

    @Override
    @Transactional
    public ProductResponse activate(UUID id) {
        return setActive(id, true);
    }

    @Override
    @Transactional
    public ProductResponse deactivate(UUID id) {
        return setActive(id, false);
    }

    private ProductResponse setActive(UUID id, boolean active) {
        UUID companyId = currentCompanyId();

        Product product = getByIdOrThrow(companyId, id);

        if (product.isActive() != active) {
            if (active) product.activate();
            else product.deactivate();
            productRepository.save(product);
        }

        ProductSku sku = skuRepository.findFirstByCompanyIdAndProductIdOrderByCreatedDateAsc(companyId, product.getId())
                .orElse(null);

        if (sku != null && sku.isActive() != active) {
            sku.setActive(active);
            skuRepository.save(sku);
        }

        product.setBaseSku(sku);
        return productMapper.toResponse(product);
    }

    private void applyRequest(Product product, ProductCreateRequest r) {
        product.setName(r.name());
        product.setDescription(r.description());
        product.setType(r.type());
        product.setCode(r.code());
        product.setPrice(r.price());
        product.setSellable(Boolean.TRUE.equals(r.sellable()));
        product.setTrackInventory(r.trackInventory());
        product.setTrackLot(r.trackLot());
        product.setTrackExpiry(r.trackExpiry());
        product.setAllowDiscount(r.allowDiscount());
        product.setMetadata(r.metadata());
    }

    private void applyRequest(Product product, ProductUpdateRequest r) {
        product.setName(r.name());
        product.setDescription(r.description());
        product.setType(r.type());
        product.setCode(r.code());
        product.setPrice(r.price());
        product.setSellable(Boolean.TRUE.equals(r.sellable()));
        product.setTrackInventory(r.trackInventory());
        product.setTrackLot(r.trackLot());
        product.setTrackExpiry(r.trackExpiry());
        product.setAllowDiscount(r.allowDiscount());
        product.setMetadata(r.metadata());
    }

    private ProductSku ensureBaseSku(UUID companyId, Product product) {
        return skuRepository.findFirstByCompanyIdAndProductIdOrderByCreatedDateAsc(companyId, product.getId())
                .orElseGet(() -> createBaseSku(companyId, product));
    }

    private ProductSku getBaseSkuOrThrow(UUID companyId, UUID productId) {
        return skuRepository.findFirstByCompanyIdAndProductIdOrderByCreatedDateAsc(companyId, productId)
                .orElseThrow(() -> new BusinessException(4404, "Base SKU not found for product: " + productId));
    }

    private ProductSku createBaseSku(UUID companyId, Product product) {
        ProductSku sku = new ProductSku();
        sku.setCompanyId(companyId);
        sku.setProduct(product);

        sku.setCode(buildSkuCode(companyId, product));
        sku.setName(product.getName());
        sku.setCurrency(product.getCurrency());
        sku.setPrice(product.getPrice());
        sku.setSellable(product.isSellable());
        sku.setActive(product.isActive());
        sku.setMetadata(null);

        return skuRepository.save(sku);
    }

    private void syncBaseSkuFromProduct(UUID companyId, Product product, ProductSku sku) {
        sku.setName(product.getName());
        sku.setPrice(product.getPrice());
        sku.setSellable(product.isSellable());
        sku.setActive(product.isActive());

        if (product.getCode() != null && !product.getCode().isBlank()) {
            String desired = product.getCode().trim();
            if (!desired.equalsIgnoreCase(sku.getCode())) {
                if (skuRepository.existsByCompanyIdAndCodeIgnoreCase(companyId, desired)) {
                    throw new BusinessException(4411, "SKU code already exists: " + desired);
                }
                sku.setCode(desired);
            }
        }

        skuRepository.save(sku);
    }

    private Map<UUID, ProductSku> fetchBaseSkus(UUID companyId, List<UUID> productIds) {
        if (productIds == null || productIds.isEmpty()) return Map.of();

        List<ProductSku> skus = skuRepository.findByCompanyIdAndProductIdInOrderByProductIdAscCreatedDateAsc(companyId, productIds);

        Map<UUID, ProductSku> base = new HashMap<>();
        for (ProductSku s : skus) {
            UUID pid = s.getProduct().getId();
            base.putIfAbsent(pid, s);
        }
        return base;
    }

    private String buildSkuCode(UUID companyId, Product product) {
        if (product.getCode() != null && !product.getCode().isBlank()) {
            String code = product.getCode().trim();
            if (skuRepository.existsByCompanyIdAndCodeIgnoreCase(companyId, code)) {
                throw new BusinessException(4411, "SKU code already exists: " + code);
            }
            return code;
        }
        return "SKU-" + product.getId().toString().substring(0, 8).toUpperCase();
    }

    // --------------------
    // Lookups / validations
    // --------------------
    private Product getByIdOrThrow(UUID companyId, UUID id) {
        return productRepository.findByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> NotFoundException.of("Product", id));
    }

    private Currency resolveCurrency(String code) {
        return currencyRepository.findById(code)
                .orElseThrow(() -> new NotFoundException("Currency not found: " + code));
    }

    private UnitOfMeasure resolveUom(Integer id) {
        return uomRepository.findById(id)
                .orElseThrow(() -> NotFoundException.of("UnitOfMeasure", id));
    }

    private Tax resolveTaxOrNull(Integer id) {
        if (id == null) return null;
        return taxRepository.findById(id)
                .orElseThrow(() -> NotFoundException.of("Tax", id));
    }

    private Set<Category> resolveCategories(UUID companyId, List<Long> ids) {
        if (ids == null || ids.isEmpty()) return Collections.emptySet();

        List<Category> found = categoryRepository.findAllById(ids);
        Map<Long, Category> byId = found.stream().collect(Collectors.toMap(Category::getId, c -> c));

        for (Long id : ids) {
            Category c = byId.get(id);
            if (c == null) throw NotFoundException.of("Category", id);
            if (!companyId.equals(c.getCompanyId())) {
                throw new BusinessException(4410, "Category does not belong to current company: " + id);
            }
        }
        return new LinkedHashSet<>(found);
    }
}
