package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsSearchRequest {

    @JsonProperty("query")
    private final String query;
    @JsonProperty("brands_ids")
    private final List<String> brandsIds;
    @JsonProperty("include_disabled")
    private final Boolean includeDisabled;
    @JsonProperty("pagination")
    private final BrandsSearchPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsSearchRequest(@JsonProperty("query") String query,
            @JsonProperty("brands_ids") List<String> brandsIds,
            @JsonProperty("include_disabled") Boolean includeDisabled,
            @JsonProperty("pagination") BrandsSearchPagination pagination) {
        this.query = query;
        this.brandsIds = brandsIds;
        this.includeDisabled = includeDisabled;
        this.pagination = pagination;
    }

    public String query() {
        return this.query;
    }

    public List<String> brandsIds() {
        return this.brandsIds;
    }

    public Boolean includeDisabled() {
        return this.includeDisabled;
    }

    public BrandsSearchPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsSearchRequest)) {
            return false;
        }
        BrandsSearchRequest other = (BrandsSearchRequest) obj;
        return java.util.Objects.equals(this.query, other.query)
                && java.util.Objects.equals(this.brandsIds, other.brandsIds)
                && java.util.Objects.equals(this.includeDisabled, other.includeDisabled)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.query, this.brandsIds, this.includeDisabled, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsSearchRequest[")
                .append("query=").append(this.query)
                .append(", brandsIds=").append(this.brandsIds)
                .append(", includeDisabled=").append(this.includeDisabled)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String query;
        private List<String> brandsIds;
        private Boolean includeDisabled;
        private BrandsSearchPagination pagination;

        public Builder query(String value) {
            this.query = value;
            return this;
        }

        public Builder brandsIds(List<String> value) {
            this.brandsIds = value;
            return this;
        }

        public Builder includeDisabled(Boolean value) {
            this.includeDisabled = value;
            return this;
        }

        public Builder pagination(BrandsSearchPagination value) {
            this.pagination = value;
            return this;
        }

        public BrandsSearchRequest build() {
            return new BrandsSearchRequest(query, brandsIds, includeDisabled, pagination);
        }
    }
}
