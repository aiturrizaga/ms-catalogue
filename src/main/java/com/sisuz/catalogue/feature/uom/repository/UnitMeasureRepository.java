package com.sisuz.catalogue.feature.uom.repository;

import com.sisuz.catalogue.feature.uom.entity.UnitOfMeasure;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UnitMeasureRepository extends JpaRepository<UnitOfMeasure, Integer> {
    List<UnitOfMeasure> findAllByOrderByCategoryAscNameAsc();
}
