package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerCabinetCreateRequest {

    @JsonProperty("legal_entity_id")
    private final String legalEntityId;
    @JsonProperty("brand_name")
    private final String brandName;
    @JsonProperty("brand_code")
    private final String brandCode;
    @JsonProperty("market")
    private final String market;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerCabinetCreateRequest(@JsonProperty("legal_entity_id") String legalEntityId,
            @JsonProperty("brand_name") String brandName,
            @JsonProperty("brand_code") String brandCode,
            @JsonProperty("market") String market) {
        this.legalEntityId = legalEntityId;
        this.brandName = brandName;
        this.brandCode = brandCode;
        this.market = market;
    }

    public String legalEntityId() {
        return this.legalEntityId;
    }

    public String brandName() {
        return this.brandName;
    }

    public String brandCode() {
        return this.brandCode;
    }

    public String market() {
        return this.market;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerCabinetCreateRequest)) {
            return false;
        }
        PartnerCabinetCreateRequest other = (PartnerCabinetCreateRequest) obj;
        return java.util.Objects.equals(this.legalEntityId, other.legalEntityId)
                && java.util.Objects.equals(this.brandName, other.brandName)
                && java.util.Objects.equals(this.brandCode, other.brandCode)
                && java.util.Objects.equals(this.market, other.market);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.legalEntityId, this.brandName, this.brandCode, this.market);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerCabinetCreateRequest[")
                .append("legalEntityId=").append(this.legalEntityId)
                .append(", brandName=").append(this.brandName)
                .append(", brandCode=").append(this.brandCode)
                .append(", market=").append(this.market)
                .append(']').toString();
    }

    public void validate() {
        if (legalEntityId == null) {
            throw new IllegalArgumentException("PartnerCabinetCreateRequest.legalEntityId is required");
        }

        if (brandName == null) {
            throw new IllegalArgumentException("PartnerCabinetCreateRequest.brandName is required");
        }

        if (market == null) {
            throw new IllegalArgumentException("PartnerCabinetCreateRequest.market is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String legalEntityId;
        private String brandName;
        private String brandCode;
        private String market;

        public Builder legalEntityId(String value) {
            this.legalEntityId = value;
            return this;
        }

        public Builder brandName(String value) {
            this.brandName = value;
            return this;
        }

        public Builder brandCode(String value) {
            this.brandCode = value;
            return this;
        }

        public Builder market(String value) {
            this.market = value;
            return this;
        }

        public PartnerCabinetCreateRequest build() {
            return new PartnerCabinetCreateRequest(legalEntityId, brandName, brandCode, market);
        }
    }
}
