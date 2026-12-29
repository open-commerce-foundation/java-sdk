package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class Accrual {

    @JsonProperty("accrual_id")
    private final String accrualId;
    @JsonProperty("date")
    private final OffsetDateTime date;
    @JsonProperty("accrual_scope")
    private final AccrualScope accrualScope;
    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("return_id")
    private final String returnId;
    @JsonProperty("item")
    private final MerchantOrderItem item;
    @JsonProperty("entries")
    private final List<AccrualEntry> entries;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public Accrual(@JsonProperty("accrual_id") String accrualId,
            @JsonProperty("date") OffsetDateTime date,
            @JsonProperty("accrual_scope") AccrualScope accrualScope,
            @JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("return_id") String returnId,
            @JsonProperty("item") MerchantOrderItem item,
            @JsonProperty("entries") List<AccrualEntry> entries) {
        this.accrualId = accrualId;
        this.date = date;
        this.accrualScope = accrualScope;
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.returnId = returnId;
        this.item = item;
        this.entries = entries;
    }

    public String accrualId() {
        return this.accrualId;
    }

    public OffsetDateTime date() {
        return this.date;
    }

    public AccrualScope accrualScope() {
        return this.accrualScope;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String returnId() {
        return this.returnId;
    }

    public MerchantOrderItem item() {
        return this.item;
    }

    public List<AccrualEntry> entries() {
        return this.entries;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Accrual)) {
            return false;
        }
        Accrual other = (Accrual) obj;
        return java.util.Objects.equals(this.accrualId, other.accrualId)
                && java.util.Objects.equals(this.date, other.date)
                && java.util.Objects.equals(this.accrualScope, other.accrualScope)
                && java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.returnId, other.returnId)
                && java.util.Objects.equals(this.item, other.item)
                && java.util.Objects.equals(this.entries, other.entries);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.accrualId, this.date, this.accrualScope, this.merchantOrderId,
                this.clientOrderId, this.returnId, this.item, this.entries);
    }

    @Override
    public String toString() {
        return new StringBuilder("Accrual[")
                .append("accrualId=").append(this.accrualId)
                .append(", date=").append(this.date)
                .append(", accrualScope=").append(this.accrualScope)
                .append(", merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", returnId=").append(this.returnId)
                .append(", item=").append(this.item)
                .append(", entries=").append(this.entries)
                .append(']').toString();
    }

    public void validate() {
        if (accrualId == null) {
            throw new IllegalArgumentException("Accrual.accrualId is required");
        }

        if (date == null) {
            throw new IllegalArgumentException("Accrual.date is required");
        }

        if (accrualScope == null) {
            throw new IllegalArgumentException("Accrual.accrualScope is required");
        }

        if (item != null) {
            item.validate();
        }

        if (entries == null) {
            throw new IllegalArgumentException("Accrual.entries is required");
        }
        if (entries != null) {
            for (var item2 : entries) {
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

        private String accrualId;
        private OffsetDateTime date;
        private AccrualScope accrualScope;
        private String merchantOrderId;
        private String clientOrderId;
        private String returnId;
        private MerchantOrderItem item;
        private List<AccrualEntry> entries;

        public Builder accrualId(String value) {
            this.accrualId = value;
            return this;
        }

        public Builder date(OffsetDateTime value) {
            this.date = value;
            return this;
        }

        public Builder accrualScope(AccrualScope value) {
            this.accrualScope = value;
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

        public Builder returnId(String value) {
            this.returnId = value;
            return this;
        }

        public Builder item(MerchantOrderItem value) {
            this.item = value;
            return this;
        }

        public Builder entries(List<AccrualEntry> value) {
            this.entries = value;
            return this;
        }

        public Accrual build() {
            return new Accrual(accrualId, date, accrualScope, merchantOrderId, clientOrderId, returnId, item,
                    entries);
        }
    }
}
