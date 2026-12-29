package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsCapabilities {

    @JsonProperty("proposals")
    private final Boolean proposals;
    @JsonProperty("revoke")
    private final Boolean revoke;
    @JsonProperty("trademark_verification")
    private final Boolean trademarkVerification;
    @JsonProperty("max_brand_ids_search_request")
    private final Long maxBrandIdsSearchRequest;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsCapabilities(@JsonProperty("proposals") Boolean proposals,
            @JsonProperty("revoke") Boolean revoke,
            @JsonProperty("trademark_verification") Boolean trademarkVerification,
            @JsonProperty("max_brand_ids_search_request") Long maxBrandIdsSearchRequest) {
        this.proposals = proposals;
        this.revoke = revoke;
        this.trademarkVerification = trademarkVerification;
        this.maxBrandIdsSearchRequest = maxBrandIdsSearchRequest;
    }

    public Boolean proposals() {
        return this.proposals;
    }

    public Boolean revoke() {
        return this.revoke;
    }

    public Boolean trademarkVerification() {
        return this.trademarkVerification;
    }

    public Long maxBrandIdsSearchRequest() {
        return this.maxBrandIdsSearchRequest;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsCapabilities)) {
            return false;
        }
        BrandsCapabilities other = (BrandsCapabilities) obj;
        return java.util.Objects.equals(this.proposals, other.proposals)
                && java.util.Objects.equals(this.revoke, other.revoke)
                && java.util.Objects.equals(this.trademarkVerification, other.trademarkVerification)
                && java.util.Objects.equals(this.maxBrandIdsSearchRequest, other.maxBrandIdsSearchRequest);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.proposals, this.revoke, this.trademarkVerification,
                this.maxBrandIdsSearchRequest);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsCapabilities[")
                .append("proposals=").append(this.proposals)
                .append(", revoke=").append(this.revoke)
                .append(", trademarkVerification=").append(this.trademarkVerification)
                .append(", maxBrandIdsSearchRequest=").append(this.maxBrandIdsSearchRequest)
                .append(']').toString();
    }

    public void validate() {
        if (proposals == null) {
            throw new IllegalArgumentException("BrandsCapabilities.proposals is required");
        }

        if (revoke == null) {
            throw new IllegalArgumentException("BrandsCapabilities.revoke is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean proposals;
        private Boolean revoke;
        private Boolean trademarkVerification;
        private Long maxBrandIdsSearchRequest;

        public Builder proposals(Boolean value) {
            this.proposals = value;
            return this;
        }

        public Builder revoke(Boolean value) {
            this.revoke = value;
            return this;
        }

        public Builder trademarkVerification(Boolean value) {
            this.trademarkVerification = value;
            return this;
        }

        public Builder maxBrandIdsSearchRequest(Long value) {
            this.maxBrandIdsSearchRequest = value;
            return this;
        }

        public BrandsCapabilities build() {
            return new BrandsCapabilities(proposals, revoke, trademarkVerification, maxBrandIdsSearchRequest);
        }
    }
}
