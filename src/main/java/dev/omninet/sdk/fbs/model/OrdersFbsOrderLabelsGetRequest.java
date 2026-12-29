package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderLabelsGetRequest {

    @JsonProperty("merchant_order_id")
    private final List<String> merchantOrderId;
    @JsonProperty("format")
    private final String format;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderLabelsGetRequest(@JsonProperty("merchant_order_id") List<String> merchantOrderId,
            @JsonProperty("format") String format) {
        this.merchantOrderId = merchantOrderId;
        this.format = format;
    }

    public List<String> merchantOrderId() {
        return this.merchantOrderId;
    }

    public String format() {
        return this.format;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderLabelsGetRequest)) {
            return false;
        }
        OrdersFbsOrderLabelsGetRequest other = (OrdersFbsOrderLabelsGetRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.format, other.format);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.format);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderLabelsGetRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", format=").append(this.format)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsOrderLabelsGetRequest.merchantOrderId is required");
        }

        if (format == null) {
            throw new IllegalArgumentException("OrdersFbsOrderLabelsGetRequest.format is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderId;
        private String format;

        public Builder merchantOrderId(List<String> value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder format(String value) {
            this.format = value;
            return this;
        }

        public OrdersFbsOrderLabelsGetRequest build() {
            return new OrdersFbsOrderLabelsGetRequest(merchantOrderId, format);
        }
    }
}
