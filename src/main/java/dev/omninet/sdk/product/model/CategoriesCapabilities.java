package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CategoriesCapabilities {

    @JsonProperty("tree_depth")
    private final Long treeDepth;
    @JsonProperty("max_categories_ids_list_request")
    private final Long maxCategoriesIdsListRequest;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CategoriesCapabilities(@JsonProperty("tree_depth") Long treeDepth,
            @JsonProperty("max_categories_ids_list_request") Long maxCategoriesIdsListRequest) {
        this.treeDepth = treeDepth;
        this.maxCategoriesIdsListRequest = maxCategoriesIdsListRequest;
    }

    public Long treeDepth() {
        return this.treeDepth;
    }

    public Long maxCategoriesIdsListRequest() {
        return this.maxCategoriesIdsListRequest;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoriesCapabilities)) {
            return false;
        }
        CategoriesCapabilities other = (CategoriesCapabilities) obj;
        return java.util.Objects.equals(this.treeDepth, other.treeDepth)
                && java.util.Objects.equals(this.maxCategoriesIdsListRequest,
                        other.maxCategoriesIdsListRequest);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.treeDepth, this.maxCategoriesIdsListRequest);
    }

    @Override
    public String toString() {
        return new StringBuilder("CategoriesCapabilities[")
                .append("treeDepth=").append(this.treeDepth)
                .append(", maxCategoriesIdsListRequest=").append(this.maxCategoriesIdsListRequest)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long treeDepth;
        private Long maxCategoriesIdsListRequest;

        public Builder treeDepth(Long value) {
            this.treeDepth = value;
            return this;
        }

        public Builder maxCategoriesIdsListRequest(Long value) {
            this.maxCategoriesIdsListRequest = value;
            return this;
        }

        public CategoriesCapabilities build() {
            return new CategoriesCapabilities(treeDepth, maxCategoriesIdsListRequest);
        }
    }
}
