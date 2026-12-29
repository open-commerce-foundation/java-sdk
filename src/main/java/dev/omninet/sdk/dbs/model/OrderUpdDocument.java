package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderUpdDocument {

    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;
    @JsonProperty("upd_number")
    private final String updNumber;
    @JsonProperty("upd_date")
    private final String updDate;
    @JsonProperty("errors")
    private final List<OrderUpdFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderUpdDocument(@JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("merchant_order_ids") List<String> merchantOrderIds,
            @JsonProperty("upd_number") String updNumber,
            @JsonProperty("upd_date") String updDate,
            @JsonProperty("errors") List<OrderUpdFieldError> errors) {
        this.clientOrderId = clientOrderId;
        this.merchantOrderIds = merchantOrderIds;
        this.updNumber = updNumber;
        this.updDate = updDate;
        this.errors = errors;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
    }

    public String updNumber() {
        return this.updNumber;
    }

    public String updDate() {
        return this.updDate;
    }

    public List<OrderUpdFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderUpdDocument)) {
            return false;
        }
        OrderUpdDocument other = (OrderUpdDocument) obj;
        return java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds)
                && java.util.Objects.equals(this.updNumber, other.updNumber)
                && java.util.Objects.equals(this.updDate, other.updDate)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.clientOrderId, this.merchantOrderIds, this.updNumber, this.updDate,
                this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderUpdDocument[")
                .append("clientOrderId=").append(this.clientOrderId)
                .append(", merchantOrderIds=").append(this.merchantOrderIds)
                .append(", updNumber=").append(this.updNumber)
                .append(", updDate=").append(this.updDate)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (errors != null) {
            for (var item2 : errors) {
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

        private String clientOrderId;
        private List<String> merchantOrderIds;
        private String updNumber;
        private String updDate;
        private List<OrderUpdFieldError> errors;

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
            return this;
        }

        public Builder updNumber(String value) {
            this.updNumber = value;
            return this;
        }

        public Builder updDate(String value) {
            this.updDate = value;
            return this;
        }

        public Builder errors(List<OrderUpdFieldError> value) {
            this.errors = value;
            return this;
        }

        public OrderUpdDocument build() {
            return new OrderUpdDocument(clientOrderId, merchantOrderIds, updNumber, updDate, errors);
        }
    }
}
