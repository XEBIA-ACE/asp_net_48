package com.catalog.browsing.domain.model;

/**
 * Domain entity representing a catalog section / top-level category (C4: CatalogSection).
 */
public class CatalogSection {

    private final CatalogSectionId id;
    private final String name;
    private final String slug;
    private final String description;
    private final CatalogSectionId parentId;
    private final Integer displayOrder;

    public CatalogSection(
            CatalogSectionId id,
            String name,
            String slug,
            String description,
            CatalogSectionId parentId,
            Integer displayOrder) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.description = description;
        this.parentId = parentId;
        this.displayOrder = displayOrder;
    }

    public CatalogSectionId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public String getDescription() {
        return description;
    }

    public CatalogSectionId getParentId() {
        return parentId;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public boolean isRoot() {
        return parentId == null;
    }
}
