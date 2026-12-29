package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DbsTrackingGetItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("courier_search_deadline_at")
    private final OffsetDateTime courierSearchDeadlineAt;
    @JsonProperty("status_history")
    private final List<DbsTrackingStatusHistoryItem> statusHistory;
    @JsonProperty("courier")
    private final DbsTrackingCourier courier;
    @JsonProperty("courier_location")
    private final DbsTrackingLocation courierLocation;
    @JsonProperty("destination_location")
    private final DbsTrackingDestinationLocation destinationLocation;
    @JsonProperty("errors")
    private final List<DbsTrackingFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DbsTrackingGetItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("courier_search_deadline_at") OffsetDateTime courierSearchDeadlineAt,
            @JsonProperty("status_history") List<DbsTrackingStatusHistoryItem> statusHistory,
            @JsonProperty("courier") DbsTrackingCourier courier,
            @JsonProperty("courier_location") DbsTrackingLocation courierLocation,
            @JsonProperty("destination_location") DbsTrackingDestinationLocation destinationLocation,
            @JsonProperty("errors") List<DbsTrackingFieldError> errors) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.courierSearchDeadlineAt = courierSearchDeadlineAt;
        this.statusHistory = statusHistory;
        this.courier = courier;
        this.courierLocation = courierLocation;
        this.destinationLocation = destinationLocation;
        this.errors = errors;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public OffsetDateTime courierSearchDeadlineAt() {
        return this.courierSearchDeadlineAt;
    }

    public List<DbsTrackingStatusHistoryItem> statusHistory() {
        return this.statusHistory;
    }

    public DbsTrackingCourier courier() {
        return this.courier;
    }

    public DbsTrackingLocation courierLocation() {
        return this.courierLocation;
    }

    public DbsTrackingDestinationLocation destinationLocation() {
        return this.destinationLocation;
    }

    public List<DbsTrackingFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DbsTrackingGetItem)) {
            return false;
        }
        DbsTrackingGetItem other = (DbsTrackingGetItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.courierSearchDeadlineAt, other.courierSearchDeadlineAt)
                && java.util.Objects.equals(this.statusHistory, other.statusHistory)
                && java.util.Objects.equals(this.courier, other.courier)
                && java.util.Objects.equals(this.courierLocation, other.courierLocation)
                && java.util.Objects.equals(this.destinationLocation, other.destinationLocation)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.courierSearchDeadlineAt,
                this.statusHistory, this.courier, this.courierLocation, this.destinationLocation,
                this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("DbsTrackingGetItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", courierSearchDeadlineAt=").append(this.courierSearchDeadlineAt)
                .append(", statusHistory=").append(this.statusHistory)
                .append(", courier=").append(this.courier)
                .append(", courierLocation=").append(this.courierLocation)
                .append(", destinationLocation=").append(this.destinationLocation)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (statusHistory != null) {
            for (var item2 : statusHistory) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (courier != null) {
            courier.validate();
        }

        if (courierLocation != null) {
            courierLocation.validate();
        }

        if (destinationLocation != null) {
            destinationLocation.validate();
        }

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

        private String merchantOrderId;
        private String clientOrderId;
        private OffsetDateTime courierSearchDeadlineAt;
        private List<DbsTrackingStatusHistoryItem> statusHistory;
        private DbsTrackingCourier courier;
        private DbsTrackingLocation courierLocation;
        private DbsTrackingDestinationLocation destinationLocation;
        private List<DbsTrackingFieldError> errors;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder courierSearchDeadlineAt(OffsetDateTime value) {
            this.courierSearchDeadlineAt = value;
            return this;
        }

        public Builder statusHistory(List<DbsTrackingStatusHistoryItem> value) {
            this.statusHistory = value;
            return this;
        }

        public Builder courier(DbsTrackingCourier value) {
            this.courier = value;
            return this;
        }

        public Builder courierLocation(DbsTrackingLocation value) {
            this.courierLocation = value;
            return this;
        }

        public Builder destinationLocation(DbsTrackingDestinationLocation value) {
            this.destinationLocation = value;
            return this;
        }

        public Builder errors(List<DbsTrackingFieldError> value) {
            this.errors = value;
            return this;
        }

        public DbsTrackingGetItem build() {
            return new DbsTrackingGetItem(merchantOrderId, clientOrderId, courierSearchDeadlineAt,
                    statusHistory, courier, courierLocation, destinationLocation, errors);
        }
    }
}
