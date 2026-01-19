package com.sisuz.catalogue.service.impl;

import com.sisuz.catalogue.entity.Category;
import com.sisuz.catalogue.entity.Product;
import com.sisuz.catalogue.entity.ProductSku;
import com.sisuz.catalogue.entity.UnitMeasure;
import com.sisuz.catalogue.model.mapper.ProductMapper;
import com.sisuz.catalogue.model.request.ProductCreateRequest;
import com.sisuz.catalogue.model.request.ProductSkuUpsertRequest;
import com.sisuz.catalogue.model.request.ProductUpdateRequest;
import com.sisuz.catalogue.model.response.ProductResponse;
import com.sisuz.catalogue.repository.CategoryRepository;
import com.sisuz.catalogue.repository.ProductRepository;
import com.sisuz.catalogue.repository.ProductSkuRepository;
import com.sisuz.catalogue.repository.UnitMeasureRepository;
import com.sisuz.catalogue.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductSkuRepository productSkuRepository;
    private final CategoryRepository categoryRepository;
    private final UnitMeasureRepository unitMeasureRepository;
    private final ProductMapper mapper;

    @Override
    public ProductResponse create(UUID companyId, ProductCreateRequest req) {
        validateDefaultSkuIfPresent(req.skus());

        productRepository.findByCompanyIdAndCode(companyId, req.code())
                .ifPresent(p -> {
                    throw new IllegalArgumentException("Ya existe un producto con ese code en la empresa.");
                });

        Product p = Product.builder()
                .companyId(companyId)
                .code(req.code())
                .name(req.name())
                .description(req.description())
                .brand(req.brand())
                .currencyCode(req.currencyCode())
                .taxId(req.taxId())
                .unspsc(req.unspsc())
                .allowDiscount(req.allowDiscount())
                .allowPriceOverride(req.allowPriceOverride())
                .inventoryPolicy(req.inventoryPolicy())
                .trackLot(Boolean.TRUE.equals(req.trackLot()))
                .trackExpiry(Boolean.TRUE.equals(req.trackExpiry()))
                .metadata(req.metadata())
                .active(true)
                .build();

        applyCategories(p, req.categoryIds());

        if (req.skus() != null && !req.skus().isEmpty()) {
            applySkusCreate(p, req.skus());
        }

        Product saved = productRepository.save(p);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse get(UUID companyId, Long id) {
        Product p = productRepository.findWithRelationsByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new EntityNotFoundException("Product no encontrado: " + id));
        return mapper.toResponse(p);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponse> list(UUID companyId, Pageable pageable) {
        return productRepository.findAllByCompanyId(companyId, pageable)
                .map(mapper::toResponse);
    }

    @Override
    public ProductResponse update(UUID companyId, Long id, ProductUpdateRequest req) {
        validateDefaultSkuIfPresent(req.skus());

        Product p = productRepository.findWithRelationsByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new EntityNotFoundException("Product no encontrado: " + id));

        p.setCode(req.code());
        p.setName(req.name());
        p.setDescription(req.description());
        p.setBrand(req.brand());
        p.setCurrencyCode(req.currencyCode());
        p.setTaxId(req.taxId());
        p.setUnspsc(req.unspsc());
        p.setAllowDiscount(req.allowDiscount());
        p.setAllowPriceOverride(req.allowPriceOverride());
        p.setInventoryPolicy(req.inventoryPolicy());
        p.setTrackLot(Boolean.TRUE.equals(req.trackLot()));
        p.setTrackExpiry(Boolean.TRUE.equals(req.trackExpiry()));
        p.setMetadata(req.metadata());

        replaceCategories(p, req.categoryIds());

        if (req.skus() != null) {
            upsertSkus(p, req.skus());
        }

        Product saved = productRepository.save(p);
        return mapper.toResponse(saved);
    }

    @Override
    public void deactivate(UUID companyId, Long id) {
        Product p = productRepository.findById(id)
                .filter(prod -> companyId.equals(prod.getCompanyId()))
                .orElseThrow(() -> new EntityNotFoundException("Product no encontrado: " + id));

        p.setActive(false);
        productRepository.save(p);
    }

    private void applyCategories(Product p, List<UUID> categoryIds) {
        if (categoryIds == null || categoryIds.isEmpty()) return;

        List<Category> cats = categoryRepository.findAllById(categoryIds);

        if (cats.size() != new HashSet<>(categoryIds).size()) {
            throw new EntityNotFoundException("Una o más categorías no existen.");
        }

        cats.forEach(p::addCategory);
    }

    /**
     * UPDATE rule:
     * - categoryIds == null => no toca
     * - categoryIds empty => limpia todo
     * - categoryIds con valores => reemplaza
     */
    private void replaceCategories(Product p, List<UUID> categoryIds) {
        if (categoryIds == null) return;

        p.getProductCategories().clear();
        applyCategories(p, categoryIds);
    }

    private void applySkusCreate(Product p, List<ProductSkuUpsertRequest> skuReqs) {
        for (ProductSkuUpsertRequest r : skuReqs) {
            ProductSku sku = ProductSku.builder()
                    .product(p)
                    .skuCode(r.skuCode())
                    .barcode(r.barcode())
                    .name(r.name())
                    .uom(getUom(r.uomId()))
                    .salePrice(r.salePrice())
                    .costPrice(r.costPrice())
                    .isDefault(r.isDefault())
                    .isBaseUnit(Boolean.TRUE.equals(r.isBaseUnit()))
                    .baseSku(r.baseSkuId() != null ? getExistingSku(r.baseSkuId()) : null)
                    .baseQty(r.baseQty())
                    .active(true)
                    .build();

            p.addSku(sku);
        }
    }

    /**
     * UPDATE rule when skus != null:
     * - create si id==null
     * - update si id existe y pertenece al producto
     * - los existentes que NO vengan en la lista => se desactivan (soft delete)
     */
    private void upsertSkus(Product p, List<ProductSkuUpsertRequest> skuReqs) {
        Map<Long, ProductSku> currentById = p.getSkus().stream()
                .filter(s -> s.getId() != null)
                .collect(Collectors.toMap(ProductSku::getId, Function.identity()));

        Set<Long> incomingIds = new HashSet<>();

        for (ProductSkuUpsertRequest r : skuReqs) {
            if (r.id() == null) {
                ProductSku sku = ProductSku.builder()
                        .product(p)
                        .skuCode(r.skuCode())
                        .barcode(r.barcode())
                        .name(r.name())
                        .uom(getUom(r.uomId()))
                        .salePrice(r.salePrice())
                        .costPrice(r.costPrice())
                        .isDefault(r.isDefault())
                        .isBaseUnit(Boolean.TRUE.equals(r.isBaseUnit()))
                        .baseSku(r.baseSkuId() != null ? getExistingSku(r.baseSkuId()) : null)
                        .baseQty(r.baseQty())
                        .active(true)
                        .build();
                p.addSku(sku);
                continue;
            }

            incomingIds.add(r.id());

            ProductSku sku = currentById.get(r.id());
            if (sku == null) {
                throw new EntityNotFoundException("SKU no pertenece al producto o no existe: " + r.id());
            }

            sku.setSkuCode(r.skuCode());
            sku.setBarcode(r.barcode());
            sku.setName(r.name());
            sku.setUom(getUom(r.uomId()));
            sku.setSalePrice(r.salePrice());
            sku.setCostPrice(r.costPrice());
            sku.setIsDefault(r.isDefault());
            sku.setIsBaseUnit(Boolean.TRUE.equals(r.isBaseUnit()));
            sku.setBaseSku(r.baseSkuId() != null ? getExistingSku(r.baseSkuId()) : null);
            sku.setBaseQty(r.baseQty());
        }

        for (ProductSku sku : p.getSkus()) {
            if (sku.getId() != null && !incomingIds.contains(sku.getId())) {
                sku.setActive(false);
            }
        }
    }

    private UnitMeasure getUom(Integer uomId) {
        return unitMeasureRepository.findById(uomId)
                .orElseThrow(() -> new EntityNotFoundException("UnitMeasure no existe: " + uomId));
    }

    private ProductSku getExistingSku(Long skuId) {
        return productSkuRepository.findById(skuId)
                .orElseThrow(() -> new EntityNotFoundException("baseSku no existe: " + skuId));
    }

    private void validateDefaultSkuIfPresent(List<ProductSkuUpsertRequest> skus) {
        if (skus == null || skus.isEmpty()) return;
        long defaults = skus.stream().filter(s -> Boolean.TRUE.equals(s.isDefault())).count();
        if (defaults > 1) throw new IllegalArgumentException("Solo un SKU puede ser default por producto.");
    }
}
