package com.catalog.browsing.domain.repository;

import com.catalog.browsing.domain.model.CatalogSection;
import com.catalog.browsing.domain.model.CatalogSectionId;

import java.util.List;
import java.util.Optional;

/**
 * Domain repository abstraction for catalog sections / top-level categories (C4: CatalogSectionRepository).
 */
public interface CatalogSectionRepository {

    boolean exists(CatalogSectionId sectionId);

    Optional<CatalogSection> findById(CatalogSectionId sectionId);

    List<CatalogSection> findRootCategories();
}
