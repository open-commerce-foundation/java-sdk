package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderProductRequirements {

    @JsonProperty("requires_change_country")
    private final Boolean requiresChangeCountry;
    @JsonProperty("requires_gtd")
    private final Boolean requiresGtd;
    @JsonProperty("requires_country")
    private final Boolean requiresCountry;
    @JsonProperty("requires_mandatory_mark")
    private final Boolean requiresMandatoryMark;
    @JsonProperty("requires_jw_uin")
    private final Boolean requiresJwUin;
    @JsonProperty("requires_rnpt")
    private final Boolean requiresRnpt;
    @JsonProperty("requires_weight")
    private final Boolean requiresWeight;
    @JsonProperty("requires_imei")
    private final Boolean requiresImei;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderProductRequirements(
            @JsonProperty("requires_change_country") Boolean requiresChangeCountry,
            @JsonProperty("requires_gtd") Boolean requiresGtd,
            @JsonProperty("requires_country") Boolean requiresCountry,
            @JsonProperty("requires_mandatory_mark") Boolean requiresMandatoryMark,
            @JsonProperty("requires_jw_uin") Boolean requiresJwUin,
            @JsonProperty("requires_rnpt") Boolean requiresRnpt,
            @JsonProperty("requires_weight") Boolean requiresWeight,
            @JsonProperty("requires_imei") Boolean requiresImei) {
        this.requiresChangeCountry = requiresChangeCountry;
        this.requiresGtd = requiresGtd;
        this.requiresCountry = requiresCountry;
        this.requiresMandatoryMark = requiresMandatoryMark;
        this.requiresJwUin = requiresJwUin;
        this.requiresRnpt = requiresRnpt;
        this.requiresWeight = requiresWeight;
        this.requiresImei = requiresImei;
    }

    public Boolean requiresChangeCountry() {
        return this.requiresChangeCountry;
    }

    public Boolean requiresGtd() {
        return this.requiresGtd;
    }

    public Boolean requiresCountry() {
        return this.requiresCountry;
    }

    public Boolean requiresMandatoryMark() {
        return this.requiresMandatoryMark;
    }

    public Boolean requiresJwUin() {
        return this.requiresJwUin;
    }

    public Boolean requiresRnpt() {
        return this.requiresRnpt;
    }

    public Boolean requiresWeight() {
        return this.requiresWeight;
    }

    public Boolean requiresImei() {
        return this.requiresImei;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderProductRequirements)) {
            return false;
        }
        OrdersFbsOrderProductRequirements other = (OrdersFbsOrderProductRequirements) obj;
        return java.util.Objects.equals(this.requiresChangeCountry, other.requiresChangeCountry)
                && java.util.Objects.equals(this.requiresGtd, other.requiresGtd)
                && java.util.Objects.equals(this.requiresCountry, other.requiresCountry)
                && java.util.Objects.equals(this.requiresMandatoryMark, other.requiresMandatoryMark)
                && java.util.Objects.equals(this.requiresJwUin, other.requiresJwUin)
                && java.util.Objects.equals(this.requiresRnpt, other.requiresRnpt)
                && java.util.Objects.equals(this.requiresWeight, other.requiresWeight)
                && java.util.Objects.equals(this.requiresImei, other.requiresImei);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requiresChangeCountry, this.requiresGtd, this.requiresCountry,
                this.requiresMandatoryMark, this.requiresJwUin, this.requiresRnpt, this.requiresWeight,
                this.requiresImei);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderProductRequirements[")
                .append("requiresChangeCountry=").append(this.requiresChangeCountry)
                .append(", requiresGtd=").append(this.requiresGtd)
                .append(", requiresCountry=").append(this.requiresCountry)
                .append(", requiresMandatoryMark=").append(this.requiresMandatoryMark)
                .append(", requiresJwUin=").append(this.requiresJwUin)
                .append(", requiresRnpt=").append(this.requiresRnpt)
                .append(", requiresWeight=").append(this.requiresWeight)
                .append(", requiresImei=").append(this.requiresImei)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean requiresChangeCountry;
        private Boolean requiresGtd;
        private Boolean requiresCountry;
        private Boolean requiresMandatoryMark;
        private Boolean requiresJwUin;
        private Boolean requiresRnpt;
        private Boolean requiresWeight;
        private Boolean requiresImei;

        public Builder requiresChangeCountry(Boolean value) {
            this.requiresChangeCountry = value;
            return this;
        }

        public Builder requiresGtd(Boolean value) {
            this.requiresGtd = value;
            return this;
        }

        public Builder requiresCountry(Boolean value) {
            this.requiresCountry = value;
            return this;
        }

        public Builder requiresMandatoryMark(Boolean value) {
            this.requiresMandatoryMark = value;
            return this;
        }

        public Builder requiresJwUin(Boolean value) {
            this.requiresJwUin = value;
            return this;
        }

        public Builder requiresRnpt(Boolean value) {
            this.requiresRnpt = value;
            return this;
        }

        public Builder requiresWeight(Boolean value) {
            this.requiresWeight = value;
            return this;
        }

        public Builder requiresImei(Boolean value) {
            this.requiresImei = value;
            return this;
        }

        public OrdersFbsOrderProductRequirements build() {
            return new OrdersFbsOrderProductRequirements(requiresChangeCountry, requiresGtd, requiresCountry,
                    requiresMandatoryMark, requiresJwUin, requiresRnpt, requiresWeight, requiresImei);
        }
    }
}
