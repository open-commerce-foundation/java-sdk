package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DbsTrackingGetRequest {

    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;
    @JsonProperty("client_order_id")
    private final String clientOrderId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DbsTrackingGetRequest(@JsonProperty("merchant_order_ids") List<String> merchantOrderIds,
            @JsonProperty("client_order_id") String clientOrderId) {
        this.merchantOrderIds = merchantOrderIds;
        this.clientOrderId = clientOrderId;
    }

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DbsTrackingGetRequest)) {
            return false;
        }
        DbsTrackingGetRequest other = (DbsTrackingGetRequest) obj;
        return java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderIds, this.clientOrderId);
    }

    @Override
    public String toString() {
        return new StringBuilder("DbsTrackingGetRequest[")
                .append("merchantOrderIds=").append(this.merchantOrderIds)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderIds != null && merchantOrderIds.size() > 200) {
            throw new IllegalArgumentException("merchantOrderIds maxItems 200");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderIds;
        private String clientOrderId;

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public DbsTrackingGetRequest build() {
            return new DbsTrackingGetRequest(merchantOrderIds, clientOrderId);
        }
    }
}
