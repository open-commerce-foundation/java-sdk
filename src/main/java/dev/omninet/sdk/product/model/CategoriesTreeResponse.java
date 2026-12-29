package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CategoriesTreeResponse {

    @JsonProperty("categories")
    private final List<CategoriesTreeCategory> categories;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CategoriesTreeResponse(@JsonProperty("categories") List<CategoriesTreeCategory> categories) {
        this.categories = categories;
    }

    public List<CategoriesTreeCategory> categories() {
        return this.categories;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoriesTreeResponse)) {
            return false;
        }
        CategoriesTreeResponse other = (CategoriesTreeResponse) obj;
        return java.util.Objects.equals(this.categories, other.categories);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.categories);
    }

    @Override
    public String toString() {
        return new StringBuilder("CategoriesTreeResponse[")
                .append("categories=").append(this.categories)
                .append(']').toString();
    }

    public void validate() {
        if (categories == null) {
            throw new IllegalArgumentException("CategoriesTreeResponse.categories is required");
        }
        if (categories != null) {
            for (var item2 : categories) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<CategoriesTreeCategory> categories;

        public Builder categories(List<CategoriesTreeCategory> value) {
            this.categories = value;
            return this;
        }

        public CategoriesTreeResponse build() {
            return new CategoriesTreeResponse(categories);
        }
    }
}
