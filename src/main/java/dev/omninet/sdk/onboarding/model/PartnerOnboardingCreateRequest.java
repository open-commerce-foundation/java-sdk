package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerOnboardingCreateRequest {

    @JsonProperty("market")
    private final String market;
    @JsonProperty("legal_entity")
    private final LegalEntity legalEntity;
    @JsonProperty("cabinet")
    private final PartnerCabinetCreateInfo cabinet;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerOnboardingCreateRequest(@JsonProperty("market") String market,
            @JsonProperty("legal_entity") LegalEntity legalEntity,
            @JsonProperty("cabinet") PartnerCabinetCreateInfo cabinet) {
        this.market = market;
        this.legalEntity = legalEntity;
        this.cabinet = cabinet;
    }

    public String market() {
        return this.market;
    }

    public LegalEntity legalEntity() {
        return this.legalEntity;
    }

    public PartnerCabinetCreateInfo cabinet() {
        return this.cabinet;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerOnboardingCreateRequest)) {
            return false;
        }
        PartnerOnboardingCreateRequest other = (PartnerOnboardingCreateRequest) obj;
        return java.util.Objects.equals(this.market, other.market)
                && java.util.Objects.equals(this.legalEntity, other.legalEntity)
                && java.util.Objects.equals(this.cabinet, other.cabinet);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.market, this.legalEntity, this.cabinet);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerOnboardingCreateRequest[")
                .append("market=").append(this.market)
                .append(", legalEntity=").append(this.legalEntity)
                .append(", cabinet=").append(this.cabinet)
                .append(']').toString();
    }

    public void validate() {
        if (market == null) {
            throw new IllegalArgumentException("PartnerOnboardingCreateRequest.market is required");
        }

        if (legalEntity == null) {
            throw new IllegalArgumentException("PartnerOnboardingCreateRequest.legalEntity is required");
        }
        if (legalEntity != null) {
            legalEntity.validate();
        }

        if (cabinet != null) {
            cabinet.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String market;
        private LegalEntity legalEntity;
        private PartnerCabinetCreateInfo cabinet;

        public Builder market(String value) {
            this.market = value;
            return this;
        }

        public Builder legalEntity(LegalEntity value) {
            this.legalEntity = value;
            return this;
        }

        public Builder cabinet(PartnerCabinetCreateInfo value) {
            this.cabinet = value;
            return this;
        }

        public PartnerOnboardingCreateRequest build() {
            return new PartnerOnboardingCreateRequest(market, legalEntity, cabinet);
        }
    }
}
