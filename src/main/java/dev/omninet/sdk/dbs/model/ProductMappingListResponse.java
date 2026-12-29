package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductMappingListResponse {

    @JsonProperty("mappings")
    private final List<ProductMappingListItem> mappings;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductMappingListResponse(@JsonProperty("mappings") List<ProductMappingListItem> mappings,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.mappings = mappings;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<ProductMappingListItem> mappings() {
        return this.mappings;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Long total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductMappingListResponse)) {
            return false;
        }
        ProductMappingListResponse other = (ProductMappingListResponse) obj;
        return java.util.Objects.equals(this.mappings, other.mappings)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.mappings, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductMappingListResponse[")
                .append("mappings=").append(this.mappings)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (mappings == null) {
            throw new IllegalArgumentException("ProductMappingListResponse.mappings is required");
        }
        if (mappings != null) {
            for (var item2 : mappings) {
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

        private List<ProductMappingListItem> mappings;
        private String nextCursor;
        private Long total;

        public Builder mappings(List<ProductMappingListItem> value) {
            this.mappings = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public ProductMappingListResponse build() {
            return new ProductMappingListResponse(mappings, nextCursor, total);
        }
    }
}
