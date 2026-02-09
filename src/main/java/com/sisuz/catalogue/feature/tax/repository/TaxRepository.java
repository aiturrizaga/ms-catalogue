package com.sisuz.catalogue.feature.tax.repository;

import com.sisuz.catalogue.feature.tax.entity.Tax;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaxRepository extends JpaRepository<Tax, Integer> {
}
