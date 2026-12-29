package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderLegalInfo {

    @JsonProperty("company_name")
    private final String companyName;
    @JsonProperty("inn")
    private final String inn;
    @JsonProperty("kpp")
    private final String kpp;
    @JsonProperty("address")
    private final String address;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderLegalInfo(@JsonProperty("company_name") String companyName,
            @JsonProperty("inn") String inn,
            @JsonProperty("kpp") String kpp,
            @JsonProperty("address") String address) {
        this.companyName = companyName;
        this.inn = inn;
        this.kpp = kpp;
        this.address = address;
    }

    public String companyName() {
        return this.companyName;
    }

    public String inn() {
        return this.inn;
    }

    public String kpp() {
        return this.kpp;
    }

    public String address() {
        return this.address;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderLegalInfo)) {
            return false;
        }
        OrdersFbsOrderLegalInfo other = (OrdersFbsOrderLegalInfo) obj;
        return java.util.Objects.equals(this.companyName, other.companyName)
                && java.util.Objects.equals(this.inn, other.inn)
                && java.util.Objects.equals(this.kpp, other.kpp)
                && java.util.Objects.equals(this.address, other.address);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.companyName, this.inn, this.kpp, this.address);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderLegalInfo[")
                .append("companyName=").append(this.companyName)
                .append(", inn=").append(this.inn)
                .append(", kpp=").append(this.kpp)
                .append(", address=").append(this.address)
                .append(']').toString();
    }

    public void validate() {
        if (companyName == null) {
            throw new IllegalArgumentException("OrdersFbsOrderLegalInfo.companyName is required");
        }

        if (inn == null) {
            throw new IllegalArgumentException("OrdersFbsOrderLegalInfo.inn is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String companyName;
        private String inn;
        private String kpp;
        private String address;

        public Builder companyName(String value) {
            this.companyName = value;
            return this;
        }

        public Builder inn(String value) {
            this.inn = value;
            return this;
        }

        public Builder kpp(String value) {
            this.kpp = value;
            return this;
        }

        public Builder address(String value) {
            this.address = value;
            return this;
        }

        public OrdersFbsOrderLegalInfo build() {
            return new OrdersFbsOrderLegalInfo(companyName, inn, kpp, address);
        }
    }
}
