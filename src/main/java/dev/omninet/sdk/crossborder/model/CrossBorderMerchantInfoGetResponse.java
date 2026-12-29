package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderMerchantInfoGetResponse {

    @JsonProperty("merchants")
    private final List<CrossBorderMerchant> merchants;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;
    @JsonProperty("errors")
    private final List<CrossBorderFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderMerchantInfoGetResponse(@JsonProperty("merchants") List<CrossBorderMerchant> merchants,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total,
            @JsonProperty("errors") List<CrossBorderFieldError> errors) {
        this.merchants = merchants;
        this.nextCursor = nextCursor;
        this.total = total;
        this.errors = errors;
    }

    public List<CrossBorderMerchant> merchants() {
        return this.merchants;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Long total() {
        return this.total;
    }

    public List<CrossBorderFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderMerchantInfoGetResponse)) {
            return false;
        }
        CrossBorderMerchantInfoGetResponse other = (CrossBorderMerchantInfoGetResponse) obj;
        return java.util.Objects.equals(this.merchants, other.merchants)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchants, this.nextCursor, this.total, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderMerchantInfoGetResponse[")
                .append("merchants=").append(this.merchants)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (merchants != null) {
            for (var item2 : merchants) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (errors == null) {
            throw new IllegalArgumentException("CrossBorderMerchantInfoGetResponse.errors is required");
        }
        if (errors != null) {
            for (var item2 : errors) {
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

        private List<CrossBorderMerchant> merchants;
        private String nextCursor;
        private Long total;
        private List<CrossBorderFieldError> errors;

        public Builder merchants(List<CrossBorderMerchant> value) {
            this.merchants = value;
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

        public Builder errors(List<CrossBorderFieldError> value) {
            this.errors = value;
            return this;
        }

        public CrossBorderMerchantInfoGetResponse build() {
            return new CrossBorderMerchantInfoGetResponse(merchants, nextCursor, total, errors);
        }
    }
}
