package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LabelFboItemsGetRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("items")
    private final List<LabelFboItemsGetItem> items;
    @JsonProperty("format")
    private final LabelFormat format;
    @JsonProperty("size")
    private final LabelSize size;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LabelFboItemsGetRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("items") List<LabelFboItemsGetItem> items,
            @JsonProperty("format") LabelFormat format,
            @JsonProperty("size") LabelSize size) {
        this.shipmentId = shipmentId;
        this.items = items;
        this.format = format;
        this.size = size;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<LabelFboItemsGetItem> items() {
        return this.items;
    }

    public LabelFormat format() {
        return this.format;
    }

    public LabelSize size() {
        return this.size;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelFboItemsGetRequest)) {
            return false;
        }
        LabelFboItemsGetRequest other = (LabelFboItemsGetRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.items, other.items)
                && java.util.Objects.equals(this.format, other.format)
                && java.util.Objects.equals(this.size, other.size);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.items, this.format, this.size);
    }

    @Override
    public String toString() {
        return new StringBuilder("LabelFboItemsGetRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", items=").append(this.items)
                .append(", format=").append(this.format)
                .append(", size=").append(this.size)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("LabelFboItemsGetRequest.shipmentId is required");
        }

        if (items != null) {
            for (var item2 : items) {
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

        private String shipmentId;
        private List<LabelFboItemsGetItem> items;
        private LabelFormat format;
        private LabelSize size;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder items(List<LabelFboItemsGetItem> value) {
            this.items = value;
            return this;
        }

        public Builder format(LabelFormat value) {
            this.format = value;
            return this;
        }

        public Builder size(LabelSize value) {
            this.size = value;
            return this;
        }

        public LabelFboItemsGetRequest build() {
            return new LabelFboItemsGetRequest(shipmentId, items, format, size);
        }
    }
}
