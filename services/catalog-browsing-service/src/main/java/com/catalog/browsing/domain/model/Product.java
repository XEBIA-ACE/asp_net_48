package com.catalog.browsing.domain.model;

/**
 * Persistence-agnostic Product domain entity (C4: Product).
 * Encapsulates renderability and browsing visibility rules.
 */
public class Product {

    private final ProductId id;
    private final ProductName name;
    private final ImageUrl primaryImage;
    private final ImageUrl thumbnailImage;
    private final String shortDescription;
    private final Money price;
    private final AvailabilityStatus availability;
    private final boolean visible;

    public Product(
            ProductId id,
            ProductName name,
            ImageUrl primaryImage,
            ImageUrl thumbnailImage,
            String shortDescription,
            Money price,
            AvailabilityStatus availability,
            boolean visible) {
        this.id = id;
        this.name = name;
        this.primaryImage = primaryImage;
        this.thumbnailImage = thumbnailImage;
        this.shortDescription = shortDescription;
        this.price = price;
        this.availability = availability;
        this.visible = visible;
    }

    public ProductId getId() {
        return id;
    }

    public ProductName getName() {
        return name;
    }

    public ImageUrl getPrimaryImage() {
        return primaryImage;
    }

    public ImageUrl getThumbnailImage() {
        return thumbnailImage;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public Money getPrice() {
        return price;
    }

    public AvailabilityStatus getAvailability() {
        return availability;
    }

    /**
     * Returns true if this product meets the minimum criteria to be safely rendered in a list
     * (has non-null id and valid non-blank name, and is marked visible).
     * Missing optional fields (image, thumbnail, price, availability) do not block rendering.
     */
    public boolean isRenderableInList() {
        return visible && id != null && name != null && name.isValid();
    }

    public boolean isAvailableForBrowsing() {
        return visible && (availability == null || !availability.isUnavailable());
    }
}
