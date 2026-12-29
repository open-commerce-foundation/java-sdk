package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnListFilter {

    @JsonProperty("status")
    private final List<ReturnStatus> status;
    @JsonProperty("return_id")
    private final List<String> returnId;
    @JsonProperty("client_order_id")
    private final List<String> clientOrderId;
    @JsonProperty("merchant_order_id")
    private final List<String> merchantOrderId;
    @JsonProperty("created_at")
    private final ReturnDatePeriod createdAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnListFilter(@JsonProperty("status") List<ReturnStatus> status,
            @JsonProperty("return_id") List<String> returnId,
            @JsonProperty("client_order_id") List<String> clientOrderId,
            @JsonProperty("merchant_order_id") List<String> merchantOrderId,
            @JsonProperty("created_at") ReturnDatePeriod createdAt) {
        this.status = status;
        this.returnId = returnId;
        this.clientOrderId = clientOrderId;
        this.merchantOrderId = merchantOrderId;
        this.createdAt = createdAt;
    }

    public List<ReturnStatus> status() {
        return this.status;
    }

    public List<String> returnId() {
        return this.returnId;
    }

    public List<String> clientOrderId() {
        return this.clientOrderId;
    }

    public List<String> merchantOrderId() {
        return this.merchantOrderId;
    }

    public ReturnDatePeriod createdAt() {
        return this.createdAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnListFilter)) {
            return false;
        }
        ReturnListFilter other = (ReturnListFilter) obj;
        return java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.returnId, other.returnId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.createdAt, other.createdAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.status, this.returnId, this.clientOrderId, this.merchantOrderId,
                this.createdAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnListFilter[")
                .append("status=").append(this.status)
                .append(", returnId=").append(this.returnId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", merchantOrderId=").append(this.merchantOrderId)
                .append(", createdAt=").append(this.createdAt)
                .append(']').toString();
    }

    public void validate() {
        if (createdAt != null) {
            createdAt.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ReturnStatus> status;
        private List<String> returnId;
        private List<String> clientOrderId;
        private List<String> merchantOrderId;
        private ReturnDatePeriod createdAt;

        public Builder status(List<ReturnStatus> value) {
            this.status = value;
            return this;
        }

        public Builder returnId(List<String> value) {
            this.returnId = value;
            return this;
        }

        public Builder clientOrderId(List<String> value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder merchantOrderId(List<String> value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder createdAt(ReturnDatePeriod value) {
            this.createdAt = value;
            return this;
        }

        public ReturnListFilter build() {
            return new ReturnListFilter(status, returnId, clientOrderId, merchantOrderId, createdAt);
        }
    }
}
