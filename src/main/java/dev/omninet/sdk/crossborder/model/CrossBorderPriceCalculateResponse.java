package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPriceCalculateResponse {

    @JsonProperty("result")
    private final CrossBorderPriceCalculateResult result;
    @JsonProperty("failed")
    private final List<CrossBorderPriceCalculateFailedItem> failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPriceCalculateResponse(@JsonProperty("result") CrossBorderPriceCalculateResult result,
            @JsonProperty("failed") List<CrossBorderPriceCalculateFailedItem> failed) {
        this.result = result;
        this.failed = failed;
    }

    public CrossBorderPriceCalculateResult result() {
        return this.result;
    }

    public List<CrossBorderPriceCalculateFailedItem> failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderPriceCalculateResponse)) {
            return false;
        }
        CrossBorderPriceCalculateResponse other = (CrossBorderPriceCalculateResponse) obj;
        return java.util.Objects.equals(this.result, other.result)
                && java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.result, this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPriceCalculateResponse[")
                .append("result=").append(this.result)
                .append(", failed=").append(this.failed)
                .append(']').toString();
    }

    public void validate() {
        if (result != null) {
            result.validate();
        }

        if (failed == null) {
            throw new IllegalArgumentException("CrossBorderPriceCalculateResponse.failed is required");
        }
        if (failed != null) {
            for (var item2 : failed) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private CrossBorderPriceCalculateResult result;
        private List<CrossBorderPriceCalculateFailedItem> failed;

        public Builder result(CrossBorderPriceCalculateResult value) {
            this.result = value;
            return this;
        }

        public Builder failed(List<CrossBorderPriceCalculateFailedItem> value) {
            this.failed = value;
            return this;
        }

        public CrossBorderPriceCalculateResponse build() {
            return new CrossBorderPriceCalculateResponse(result, failed);
        }
    }
}
