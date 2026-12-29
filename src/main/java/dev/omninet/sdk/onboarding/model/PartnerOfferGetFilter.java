package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerOfferGetFilter {

    @JsonProperty("market")
    private final String market;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerOfferGetFilter(@JsonProperty("market") String market) {
        this.market = market;
    }

    public String market() {
        return this.market;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerOfferGetFilter)) {
            return false;
        }
        PartnerOfferGetFilter other = (PartnerOfferGetFilter) obj;
        return java.util.Objects.equals(this.market, other.market);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.market);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerOfferGetFilter[")
                .append("market=").append(this.market)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String market;

        public Builder market(String value) {
            this.market = value;
            return this;
        }

        public PartnerOfferGetFilter build() {
            return new PartnerOfferGetFilter(market);
        }
    }
}
