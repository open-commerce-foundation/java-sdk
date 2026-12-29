package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DictionariesGetResponse {

    @JsonProperty("values")
    private final List<DictionariesGetDictionaryValue> values;
    @JsonProperty("pagination")
    private final DictionariesGetPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DictionariesGetResponse(@JsonProperty("values") List<DictionariesGetDictionaryValue> values,
            @JsonProperty("pagination") DictionariesGetPaginationResult pagination) {
        this.values = values;
        this.pagination = pagination;
    }

    public List<DictionariesGetDictionaryValue> values() {
        return this.values;
    }

    public DictionariesGetPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DictionariesGetResponse)) {
            return false;
        }
        DictionariesGetResponse other = (DictionariesGetResponse) obj;
        return java.util.Objects.equals(this.values, other.values)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.values, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("DictionariesGetResponse[")
                .append("values=").append(this.values)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (values == null) {
            throw new IllegalArgumentException("DictionariesGetResponse.values is required");
        }
        if (values != null) {
            for (var item2 : values) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("DictionariesGetResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<DictionariesGetDictionaryValue> values;
        private DictionariesGetPaginationResult pagination;

        public Builder values(List<DictionariesGetDictionaryValue> value) {
            this.values = value;
            return this;
        }

        public Builder pagination(DictionariesGetPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public DictionariesGetResponse build() {
            return new DictionariesGetResponse(values, pagination);
        }
    }
}
