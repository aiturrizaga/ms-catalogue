package com.sisuz.catalogue.feature.currency.repository;

import com.sisuz.catalogue.feature.currency.entity.Currency;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyRepository extends JpaRepository<Currency, String> {
}
