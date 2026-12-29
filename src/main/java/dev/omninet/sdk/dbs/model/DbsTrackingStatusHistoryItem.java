package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DbsTrackingStatusHistoryItem {

    @JsonProperty("status_id")
    private final DbsTrackingStatusId statusId;
    @JsonProperty("status_name")
    private final String statusName;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DbsTrackingStatusHistoryItem(@JsonProperty("status_id") DbsTrackingStatusId statusId,
            @JsonProperty("status_name") String statusName,
            @JsonProperty("changed_at") OffsetDateTime changedAt) {
        this.statusId = statusId;
        this.statusName = statusName;
        this.changedAt = changedAt;
    }

    public DbsTrackingStatusId statusId() {
        return this.statusId;
    }

    public String statusName() {
        return this.statusName;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DbsTrackingStatusHistoryItem)) {
            return false;
        }
        DbsTrackingStatusHistoryItem other = (DbsTrackingStatusHistoryItem) obj;
        return java.util.Objects.equals(this.statusId, other.statusId)
                && java.util.Objects.equals(this.statusName, other.statusName)
                && java.util.Objects.equals(this.changedAt, other.changedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.statusId, this.statusName, this.changedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("DbsTrackingStatusHistoryItem[")
                .append("statusId=").append(this.statusId)
                .append(", statusName=").append(this.statusName)
                .append(", changedAt=").append(this.changedAt)
                .append(']').toString();
    }

    public void validate() {
        if (statusId == null) {
            throw new IllegalArgumentException("DbsTrackingStatusHistoryItem.statusId is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("DbsTrackingStatusHistoryItem.changedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private DbsTrackingStatusId statusId;
        private String statusName;
        private OffsetDateTime changedAt;

        public Builder statusId(DbsTrackingStatusId value) {
            this.statusId = value;
            return this;
        }

        public Builder statusName(String value) {
            this.statusName = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public DbsTrackingStatusHistoryItem build() {
            return new DbsTrackingStatusHistoryItem(statusId, statusName, changedAt);
        }
    }
}
