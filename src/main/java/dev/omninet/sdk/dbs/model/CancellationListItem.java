package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CancellationListItem {

    @JsonProperty("cancellation_id")
    private final Long cancellationId;
    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("status")
    private final CancellationStatus status;
    @JsonProperty("description")
    private final String description;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CancellationListItem(@JsonProperty("cancellation_id") Long cancellationId,
            @JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("status") CancellationStatus status,
            @JsonProperty("description") String description) {
        this.cancellationId = cancellationId;
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.status = status;
        this.description = description;
    }

    public Long cancellationId() {
        return this.cancellationId;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public CancellationStatus status() {
        return this.status;
    }

    public String description() {
        return this.description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CancellationListItem)) {
            return false;
        }
        CancellationListItem other = (CancellationListItem) obj;
        return java.util.Objects.equals(this.cancellationId, other.cancellationId)
                && java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.description, other.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cancellationId, this.merchantOrderId, this.clientOrderId,
                this.status, this.description);
    }

    @Override
    public String toString() {
        return new StringBuilder("CancellationListItem[")
                .append("cancellationId=").append(this.cancellationId)
                .append(", merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", status=").append(this.status)
                .append(", description=").append(this.description)
                .append(']').toString();
    }

    public void validate() {
        if (cancellationId == null) {
            throw new IllegalArgumentException("CancellationListItem.cancellationId is required");
        }

        if (merchantOrderId == null) {
            throw new IllegalArgumentException("CancellationListItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("CancellationListItem.clientOrderId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("CancellationListItem.status is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long cancellationId;
        private String merchantOrderId;
        private String clientOrderId;
        private CancellationStatus status;
        private String description;

        public Builder cancellationId(Long value) {
            this.cancellationId = value;
            return this;
        }

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder status(CancellationStatus value) {
            this.status = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public CancellationListItem build() {
            return new CancellationListItem(cancellationId, merchantOrderId, clientOrderId, status,
                    description);
        }
    }
}
