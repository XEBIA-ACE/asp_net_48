package com.catalog.browsing.application.mapper;

import com.catalog.browsing.application.model.CatalogError;
import com.catalog.browsing.application.model.ProductListResult;
import com.catalog.browsing.domain.model.AvailabilityStatus;
import com.catalog.browsing.domain.model.CatalogSection;
import com.catalog.browsing.domain.model.ImageUrl;
import com.catalog.browsing.domain.model.Money;
import com.catalog.browsing.domain.model.Product;
import com.catalog.browsing.presentation.dto.AvailabilitySummary;
import com.catalog.browsing.presentation.dto.Category;
import com.catalog.browsing.presentation.dto.CategoryListResponse;
import com.catalog.browsing.presentation.dto.ErrorResponse;
import com.catalog.browsing.presentation.dto.PriceSummary;
import com.catalog.browsing.presentation.dto.ProductListItem;
import com.catalog.browsing.presentation.dto.ProductListResponse;
import org.springframework.stereotype.Component;

import java.text.NumberFormat;
import java.time.Instant;
import java.util.Currency;
import java.util.List;
import java.util.Locale;

/**
 * Maps internal application/domain results to OpenAPI DTOs (C4: ProductListResultMapper).
 * Safely omits or nulls malformed non-critical fields (imageUrl, thumbnailUrl, price, availability)
 * to support graceful degradation on partial data.
 */
@Component
public class ProductListResultMapper {

    public ProductListResponse toResponse(ProductListResult result) {
        List<ProductListItem> items = result.items().stream()
                .map(this::toListItem)
                .toList();

        return new ProductListResponse(
                items,
                result.page(),
                result.size(),
                result.totalItems(),
                result.totalPages(),
                result.empty()
        );
    }

    public ProductListItem toListItem(Product product) {
        return new ProductListItem(
                product.getId().getValue(),
                product.getName().getValue(),
                safeImageUrl(product.getPrimaryImage()),
                safeImageUrl(product.getThumbnailImage()),
                product.getShortDescription(),
                mapPrice(product.getPrice()),
                mapAvailability(product.getAvailability())
        );
    }

    public CategoryListResponse toCategoryListResponse(List<CatalogSection> sections) {
        List<Category> categories = sections == null ? List.of() : sections.stream()
                .map(section -> new Category(
                        section.getId().getValue(),
                        section.getName(),
                        section.getSlug(),
                        section.getDescription(),
                        section.getDisplayOrder()
                ))
                .toList();

        return new CategoryListResponse(
                categories,
                categories.size(),
                categories.isEmpty()
        );
    }

    public ErrorResponse toErrorResponse(CatalogError error, String requestId, int status) {
        return new ErrorResponse(
                Instant.now().toString(),
                requestId,
                status,
                error == null ? "INTERNAL_ERROR" : error.code(),
                error == null ? "An error occurred." : error.message(),
                null
        );
    }

    private String safeImageUrl(ImageUrl imageUrl) {
        if (imageUrl == null || !imageUrl.isPresentAndValid()) {
            return null;
        }
        return imageUrl.getValue();
    }

    private PriceSummary mapPrice(Money price) {
        if (price == null || !price.isValid()) {
            return null;
        }
        String formatted = formatCurrency(price);
        return new PriceSummary(price.getAmount(), price.getCurrency(), formatted);
    }

    private String formatCurrency(Money price) {
        try {
            NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);
            nf.setCurrency(Currency.getInstance(price.getCurrency()));
            return nf.format(price.getAmount());
        } catch (IllegalArgumentException ex) {
            return price.getCurrency() + " " + price.getAmount().toPlainString();
        }
    }

    private AvailabilitySummary mapAvailability(AvailabilityStatus status) {
        if (status == null || status.getCode() == null) {
            return null;
        }
        String label = switch (status.getCode()) {
            case AvailabilityStatus.IN_STOCK -> "In Stock";
            case AvailabilityStatus.LOW_STOCK -> "Low Stock";
            case AvailabilityStatus.OUT_OF_STOCK -> "Out of Stock";
            case AvailabilityStatus.UNAVAILABLE -> "Unavailable";
            default -> status.getCode();
        };
        return new AvailabilitySummary(status.getCode(), status.isInStock(), label);
    }
}
