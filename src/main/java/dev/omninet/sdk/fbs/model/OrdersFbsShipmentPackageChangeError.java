package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageChangeError {

    @JsonProperty("code")
    private final String code;
    @JsonProperty("message")
    private final String message;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageChangeError(@JsonProperty("code") String code,
            @JsonProperty("message") String message) {
        this.code = code;
        this.message = message;
    }

    public String code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageChangeError)) {
            return false;
        }
        OrdersFbsShipmentPackageChangeError other = (OrdersFbsShipmentPackageChangeError) obj;
        return java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.message, other.message);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.code, this.message);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageChangeError[")
                .append("code=").append(this.code)
                .append(", message=").append(this.message)
                .append(']').toString();
    }

    public void validate() {
        if (code == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageChangeError.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageChangeError.message is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String code;
        private String message;

        public Builder code(String value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public OrdersFbsShipmentPackageChangeError build() {
            return new OrdersFbsShipmentPackageChangeError(code, message);
        }
    }
}
