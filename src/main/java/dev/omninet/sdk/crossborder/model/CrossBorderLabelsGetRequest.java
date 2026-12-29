package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderLabelsGetRequest {

    @JsonProperty("merchant_order_id")
    private final List<String> merchantOrderId;
    @JsonProperty("format")
    private final CrossBorderLabelsGetRequestFormatValue format;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderLabelsGetRequest(@JsonProperty("merchant_order_id") List<String> merchantOrderId,
            @JsonProperty("format") CrossBorderLabelsGetRequestFormatValue format) {
        this.merchantOrderId = merchantOrderId;
        this.format = format;
    }

    public List<String> merchantOrderId() {
        return this.merchantOrderId;
    }

    public CrossBorderLabelsGetRequestFormatValue format() {
        return this.format;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderLabelsGetRequest)) {
            return false;
        }
        CrossBorderLabelsGetRequest other = (CrossBorderLabelsGetRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.format, other.format);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.format);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderLabelsGetRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", format=").append(this.format)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("CrossBorderLabelsGetRequest.merchantOrderId is required");
        }
        if (merchantOrderId != null && merchantOrderId.size() < 1) {
            throw new IllegalArgumentException("merchantOrderId minItems 1");
        }
        if (merchantOrderId != null && merchantOrderId.size() > 100) {
            throw new IllegalArgumentException("merchantOrderId maxItems 100");
        }

        if (format == null) {
            throw new IllegalArgumentException("CrossBorderLabelsGetRequest.format is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderId;
        private CrossBorderLabelsGetRequestFormatValue format;

        public Builder merchantOrderId(List<String> value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder format(CrossBorderLabelsGetRequestFormatValue value) {
            this.format = value;
            return this;
        }

        public CrossBorderLabelsGetRequest build() {
            return new CrossBorderLabelsGetRequest(merchantOrderId, format);
        }
    }
}
