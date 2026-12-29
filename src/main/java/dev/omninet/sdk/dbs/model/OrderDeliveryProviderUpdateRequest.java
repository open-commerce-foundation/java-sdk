package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderDeliveryProviderUpdateRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("provider_posting_id")
    private final String providerPostingId;
    @JsonProperty("provider_check_url")
    private final String providerCheckUrl;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderDeliveryProviderUpdateRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("provider_posting_id") String providerPostingId,
            @JsonProperty("provider_check_url") String providerCheckUrl,
            @JsonProperty("comment") String comment) {
        this.merchantOrderId = merchantOrderId;
        this.providerPostingId = providerPostingId;
        this.providerCheckUrl = providerCheckUrl;
        this.comment = comment;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String providerPostingId() {
        return this.providerPostingId;
    }

    public String providerCheckUrl() {
        return this.providerCheckUrl;
    }

    public String comment() {
        return this.comment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderDeliveryProviderUpdateRequest)) {
            return false;
        }
        OrderDeliveryProviderUpdateRequest other = (OrderDeliveryProviderUpdateRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.providerPostingId, other.providerPostingId)
                && java.util.Objects.equals(this.providerCheckUrl, other.providerCheckUrl)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.providerPostingId, this.providerCheckUrl,
                this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderDeliveryProviderUpdateRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", providerPostingId=").append(this.providerPostingId)
                .append(", providerCheckUrl=").append(this.providerCheckUrl)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String providerPostingId;
        private String providerCheckUrl;
        private String comment;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder providerPostingId(String value) {
            this.providerPostingId = value;
            return this;
        }

        public Builder providerCheckUrl(String value) {
            this.providerCheckUrl = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public OrderDeliveryProviderUpdateRequest build() {
            return new OrderDeliveryProviderUpdateRequest(merchantOrderId, providerPostingId,
                    providerCheckUrl, comment);
        }
    }
}
