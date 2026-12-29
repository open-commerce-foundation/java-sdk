package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesListResponse {

    @JsonProperty("attributes")
    private final List<AttributesListAttributeListItem> attributes;
    @JsonProperty("pagination")
    private final AttributesListPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesListResponse(
            @JsonProperty("attributes") List<AttributesListAttributeListItem> attributes,
            @JsonProperty("pagination") AttributesListPaginationResult pagination) {
        this.attributes = attributes;
        this.pagination = pagination;
    }

    public List<AttributesListAttributeListItem> attributes() {
        return this.attributes;
    }

    public AttributesListPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesListResponse)) {
            return false;
        }
        AttributesListResponse other = (AttributesListResponse) obj;
        return java.util.Objects.equals(this.attributes, other.attributes)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.attributes, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesListResponse[")
                .append("attributes=").append(this.attributes)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (attributes == null) {
            throw new IllegalArgumentException("AttributesListResponse.attributes is required");
        }
        if (attributes != null) {
            for (var item2 : attributes) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("AttributesListResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<AttributesListAttributeListItem> attributes;
        private AttributesListPaginationResult pagination;

        public Builder attributes(List<AttributesListAttributeListItem> value) {
            this.attributes = value;
            return this;
        }

        public Builder pagination(AttributesListPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public AttributesListResponse build() {
            return new AttributesListResponse(attributes, pagination);
        }
    }
}
