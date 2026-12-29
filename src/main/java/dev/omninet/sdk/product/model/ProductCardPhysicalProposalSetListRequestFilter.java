package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalProposalSetListRequestFilter {

    @JsonProperty("request_status")
    private final ProductCardPhysicalSetResultsProposalStatus requestStatus;
    @JsonProperty("request_processed_at_from")
    private final OffsetDateTime requestProcessedAtFrom;
    @JsonProperty("request_processed_at_to")
    private final OffsetDateTime requestProcessedAtTo;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalProposalSetListRequestFilter(
            @JsonProperty("request_status") ProductCardPhysicalSetResultsProposalStatus requestStatus,
            @JsonProperty("request_processed_at_from") OffsetDateTime requestProcessedAtFrom,
            @JsonProperty("request_processed_at_to") OffsetDateTime requestProcessedAtTo) {
        this.requestStatus = requestStatus;
        this.requestProcessedAtFrom = requestProcessedAtFrom;
        this.requestProcessedAtTo = requestProcessedAtTo;
    }

    public ProductCardPhysicalSetResultsProposalStatus requestStatus() {
        return this.requestStatus;
    }

    public OffsetDateTime requestProcessedAtFrom() {
        return this.requestProcessedAtFrom;
    }

    public OffsetDateTime requestProcessedAtTo() {
        return this.requestProcessedAtTo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalProposalSetListRequestFilter)) {
            return false;
        }
        ProductCardPhysicalProposalSetListRequestFilter other = (ProductCardPhysicalProposalSetListRequestFilter) obj;
        return java.util.Objects.equals(this.requestStatus, other.requestStatus)
                && java.util.Objects.equals(this.requestProcessedAtFrom, other.requestProcessedAtFrom)
                && java.util.Objects.equals(this.requestProcessedAtTo, other.requestProcessedAtTo);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestStatus, this.requestProcessedAtFrom,
                this.requestProcessedAtTo);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalProposalSetListRequestFilter[")
                .append("requestStatus=").append(this.requestStatus)
                .append(", requestProcessedAtFrom=").append(this.requestProcessedAtFrom)
                .append(", requestProcessedAtTo=").append(this.requestProcessedAtTo)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ProductCardPhysicalSetResultsProposalStatus requestStatus;
        private OffsetDateTime requestProcessedAtFrom;
        private OffsetDateTime requestProcessedAtTo;

        public Builder requestStatus(ProductCardPhysicalSetResultsProposalStatus value) {
            this.requestStatus = value;
            return this;
        }

        public Builder requestProcessedAtFrom(OffsetDateTime value) {
            this.requestProcessedAtFrom = value;
            return this;
        }

        public Builder requestProcessedAtTo(OffsetDateTime value) {
            this.requestProcessedAtTo = value;
            return this;
        }

        public ProductCardPhysicalProposalSetListRequestFilter build() {
            return new ProductCardPhysicalProposalSetListRequestFilter(requestStatus, requestProcessedAtFrom,
                    requestProcessedAtTo);
        }
    }
}
