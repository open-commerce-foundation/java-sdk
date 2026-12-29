package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class TemplatesGetRequest {

    @JsonProperty("category_ids")
    private final List<String> categoryIds;
    @JsonProperty("locale")
    private final String locale;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public TemplatesGetRequest(@JsonProperty("category_ids") List<String> categoryIds,
            @JsonProperty("locale") String locale) {
        this.categoryIds = categoryIds;
        this.locale = locale;
    }

    public List<String> categoryIds() {
        return this.categoryIds;
    }

    public String locale() {
        return this.locale;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplatesGetRequest)) {
            return false;
        }
        TemplatesGetRequest other = (TemplatesGetRequest) obj;
        return java.util.Objects.equals(this.categoryIds, other.categoryIds)
                && java.util.Objects.equals(this.locale, other.locale);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.categoryIds, this.locale);
    }

    @Override
    public String toString() {
        return new StringBuilder("TemplatesGetRequest[")
                .append("categoryIds=").append(this.categoryIds)
                .append(", locale=").append(this.locale)
                .append(']').toString();
    }

    public void validate() {
        if (categoryIds == null) {
            throw new IllegalArgumentException("TemplatesGetRequest.categoryIds is required");
        }
        if (categoryIds != null && categoryIds.size() < 1) {
            throw new IllegalArgumentException("categoryIds minItems 1");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> categoryIds;
        private String locale;

        public Builder categoryIds(List<String> value) {
            this.categoryIds = value;
            return this;
        }

        public Builder locale(String value) {
            this.locale = value;
            return this;
        }

        public TemplatesGetRequest build() {
            return new TemplatesGetRequest(categoryIds, locale);
        }
    }
}
