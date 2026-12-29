package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsCapabilities {

    @JsonProperty("proposals")
    private final Boolean proposals;
    @JsonProperty("revoke")
    private final Boolean revoke;
    @JsonProperty("max_unit_codes_list_request")
    private final Long maxUnitCodesListRequest;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsCapabilities(@JsonProperty("proposals") Boolean proposals,
            @JsonProperty("revoke") Boolean revoke,
            @JsonProperty("max_unit_codes_list_request") Long maxUnitCodesListRequest) {
        this.proposals = proposals;
        this.revoke = revoke;
        this.maxUnitCodesListRequest = maxUnitCodesListRequest;
    }

    public Boolean proposals() {
        return this.proposals;
    }

    public Boolean revoke() {
        return this.revoke;
    }

    public Long maxUnitCodesListRequest() {
        return this.maxUnitCodesListRequest;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsCapabilities)) {
            return false;
        }
        UnitsCapabilities other = (UnitsCapabilities) obj;
        return java.util.Objects.equals(this.proposals, other.proposals)
                && java.util.Objects.equals(this.revoke, other.revoke)
                && java.util.Objects.equals(this.maxUnitCodesListRequest, other.maxUnitCodesListRequest);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.proposals, this.revoke, this.maxUnitCodesListRequest);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsCapabilities[")
                .append("proposals=").append(this.proposals)
                .append(", revoke=").append(this.revoke)
                .append(", maxUnitCodesListRequest=").append(this.maxUnitCodesListRequest)
                .append(']').toString();
    }

    public void validate() {
        if (proposals == null) {
            throw new IllegalArgumentException("UnitsCapabilities.proposals is required");
        }

        if (revoke == null) {
            throw new IllegalArgumentException("UnitsCapabilities.revoke is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean proposals;
        private Boolean revoke;
        private Long maxUnitCodesListRequest;

        public Builder proposals(Boolean value) {
            this.proposals = value;
            return this;
        }

        public Builder revoke(Boolean value) {
            this.revoke = value;
            return this;
        }

        public Builder maxUnitCodesListRequest(Long value) {
            this.maxUnitCodesListRequest = value;
            return this;
        }

        public UnitsCapabilities build() {
            return new UnitsCapabilities(proposals, revoke, maxUnitCodesListRequest);
        }
    }
}
