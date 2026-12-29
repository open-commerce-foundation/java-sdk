package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LabelFboPackagesGetRequest {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("package_ids")
    private final List<String> packageIds;
    @JsonProperty("format")
    private final LabelFormat format;
    @JsonProperty("size")
    private final LabelSize size;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LabelFboPackagesGetRequest(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("package_ids") List<String> packageIds,
            @JsonProperty("format") LabelFormat format,
            @JsonProperty("size") LabelSize size) {
        this.shipmentId = shipmentId;
        this.packageIds = packageIds;
        this.format = format;
        this.size = size;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public List<String> packageIds() {
        return this.packageIds;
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
        if (!(obj instanceof LabelFboPackagesGetRequest)) {
            return false;
        }
        LabelFboPackagesGetRequest other = (LabelFboPackagesGetRequest) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.packageIds, other.packageIds)
                && java.util.Objects.equals(this.format, other.format)
                && java.util.Objects.equals(this.size, other.size);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.packageIds, this.format, this.size);
    }

    @Override
    public String toString() {
        return new StringBuilder("LabelFboPackagesGetRequest[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", packageIds=").append(this.packageIds)
                .append(", format=").append(this.format)
                .append(", size=").append(this.size)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("LabelFboPackagesGetRequest.shipmentId is required");
        }

        if (packageIds != null && packageIds.size() < 1) {
            throw new IllegalArgumentException("packageIds minItems 1");
        }
        if (packageIds != null && new java.util.HashSet<>(packageIds).size() != packageIds.size()) {
            throw new IllegalArgumentException("packageIds must contain unique items");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String shipmentId;
        private List<String> packageIds;
        private LabelFormat format;
        private LabelSize size;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder packageIds(List<String> value) {
            this.packageIds = value;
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

        public LabelFboPackagesGetRequest build() {
            return new LabelFboPackagesGetRequest(shipmentId, packageIds, format, size);
        }
    }
}
