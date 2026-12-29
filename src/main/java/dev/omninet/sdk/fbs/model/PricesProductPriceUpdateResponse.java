package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PricesProductPriceUpdateResponse {

    @JsonProperty("processed")
    private final Long processed;
    @JsonProperty("failed")
    private final List<PricesProductPriceUpdateError> failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PricesProductPriceUpdateResponse(@JsonProperty("processed") Long processed,
            @JsonProperty("failed") List<PricesProductPriceUpdateError> failed) {
        this.processed = processed;
        this.failed = failed;
    }

    public Long processed() {
        return this.processed;
    }

    public List<PricesProductPriceUpdateError> failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PricesProductPriceUpdateResponse)) {
            return false;
        }
        PricesProductPriceUpdateResponse other = (PricesProductPriceUpdateResponse) obj;
        return java.util.Objects.equals(this.processed, other.processed)
                && java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.processed, this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("PricesProductPriceUpdateResponse[")
                .append("processed=").append(this.processed)
                .append(", failed=").append(this.failed)
                .append(']').toString();
    }

    public void validate() {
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

        private Long processed;
        private List<PricesProductPriceUpdateError> failed;

        public Builder processed(Long value) {
            this.processed = value;
            return this;
        }

        public Builder failed(List<PricesProductPriceUpdateError> value) {
            this.failed = value;
            return this;
        }

        public PricesProductPriceUpdateResponse build() {
            return new PricesProductPriceUpdateResponse(processed, failed);
        }
    }
}
