package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerOfferGetRequest {

    @JsonProperty("filter")
    private final PartnerOfferGetFilter filter;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerOfferGetRequest(@JsonProperty("filter") PartnerOfferGetFilter filter) {
        this.filter = filter;
    }

    public PartnerOfferGetFilter filter() {
        return this.filter;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerOfferGetRequest)) {
            return false;
        }
        PartnerOfferGetRequest other = (PartnerOfferGetRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerOfferGetRequest[")
                .append("filter=").append(this.filter)
                .append(']').toString();
    }

    public void validate() {
        if (filter != null) {
            filter.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private PartnerOfferGetFilter filter;

        public Builder filter(PartnerOfferGetFilter value) {
            this.filter = value;
            return this;
        }

        public PartnerOfferGetRequest build() {
            return new PartnerOfferGetRequest(filter);
        }
    }
}
