package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderMerchantInfoFilter {

    @JsonProperty("merchant_id")
    private final List<String> merchantId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderMerchantInfoFilter(@JsonProperty("merchant_id") List<String> merchantId) {
        this.merchantId = merchantId;
    }

    public List<String> merchantId() {
        return this.merchantId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderMerchantInfoFilter)) {
            return false;
        }
        CrossBorderMerchantInfoFilter other = (CrossBorderMerchantInfoFilter) obj;
        return java.util.Objects.equals(this.merchantId, other.merchantId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantId);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderMerchantInfoFilter[")
                .append("merchantId=").append(this.merchantId)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantId;

        public Builder merchantId(List<String> value) {
            this.merchantId = value;
            return this;
        }

        public CrossBorderMerchantInfoFilter build() {
            return new CrossBorderMerchantInfoFilter(merchantId);
        }
    }
}
