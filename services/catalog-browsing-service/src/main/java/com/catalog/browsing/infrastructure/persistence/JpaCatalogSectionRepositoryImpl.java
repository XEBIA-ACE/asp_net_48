package com.catalog.browsing.infrastructure.persistence;

import com.catalog.browsing.domain.model.CatalogSection;
import com.catalog.browsing.domain.model.CatalogSectionId;
import com.catalog.browsing.domain.repository.CatalogSectionRepository;
import com.catalog.browsing.infrastructure.config.DatabaseConnectionHelper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Concrete Spring repository implementation of {@link CatalogSectionRepository}
 * (C4: JpaCatalogSectionRepositoryImpl).
 *
 * <p>GAP DISCLOSURE: In-memory placeholder for top-level categories until relational
 * category tables and SQL/ORM queries are introduced in a subsequent story.
 */
@Repository
public class JpaCatalogSectionRepositoryImpl implements CatalogSectionRepository {

    private static final List<CatalogSection> SAMPLE_ROOT_CATEGORIES = List.of(
            new CatalogSection(
                    new CatalogSectionId("cat-electronics"),
                    "Electronics",
                    "electronics",
                    "Audio, computing, and personal electronics.",
                    null,
                    1
            ),
            new CatalogSection(
                    new CatalogSectionId("cat-home-office"),
                    "Home & Office",
                    "home-office",
                    "Furniture and workspace essentials.",
                    null,
                    2
            ),
            new CatalogSection(
                    new CatalogSectionId("cat-accessories"),
                    "Accessories",
                    "accessories",
                    "Cables, stands, and everyday add-ons.",
                    null,
                    3
            )
    );

    private final DatabaseConnectionHelper databaseConnectionHelper;

    public JpaCatalogSectionRepositoryImpl(DatabaseConnectionHelper databaseConnectionHelper) {
        this.databaseConnectionHelper = databaseConnectionHelper;
    }

    @Override
    public boolean exists(CatalogSectionId sectionId) {
        return findById(sectionId).isPresent();
    }

    @Override
    public Optional<CatalogSection> findById(CatalogSectionId sectionId) {
        if (sectionId == null) {
            return Optional.empty();
        }
        return SAMPLE_ROOT_CATEGORIES.stream()
                .filter(section -> section.getId().equals(sectionId))
                .findFirst();
    }

    @Override
    public List<CatalogSection> findRootCategories() {
        return SAMPLE_ROOT_CATEGORIES;
    }

    public boolean isDatabaseConfigured() {
        return databaseConnectionHelper.isConfigured();
    }
}
