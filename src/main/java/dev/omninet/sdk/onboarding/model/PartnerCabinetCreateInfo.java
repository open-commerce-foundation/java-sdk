package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerCabinetCreateInfo {

    @JsonProperty("brand_name")
    private final String brandName;
    @JsonProperty("brand_code")
    private final String brandCode;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerCabinetCreateInfo(@JsonProperty("brand_name") String brandName,
            @JsonProperty("brand_code") String brandCode) {
        this.brandName = brandName;
        this.brandCode = brandCode;
    }

    public String brandName() {
        return this.brandName;
    }

    public String brandCode() {
        return this.brandCode;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerCabinetCreateInfo)) {
            return false;
        }
        PartnerCabinetCreateInfo other = (PartnerCabinetCreateInfo) obj;
        return java.util.Objects.equals(this.brandName, other.brandName)
                && java.util.Objects.equals(this.brandCode, other.brandCode);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.brandName, this.brandCode);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerCabinetCreateInfo[")
                .append("brandName=").append(this.brandName)
                .append(", brandCode=").append(this.brandCode)
                .append(']').toString();
    }

    public void validate() {
        if (brandName == null) {
            throw new IllegalArgumentException("PartnerCabinetCreateInfo.brandName is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String brandName;
        private String brandCode;

        public Builder brandName(String value) {
            this.brandName = value;
            return this;
        }

        public Builder brandCode(String value) {
            this.brandCode = value;
            return this;
        }

        public PartnerCabinetCreateInfo build() {
            return new PartnerCabinetCreateInfo(brandName, brandCode);
        }
    }
}
