package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CancellationListFilter {

    @JsonProperty("cancellation_id")
    private final List<Long> cancellationId;
    @JsonProperty("status")
    private final List<CancellationStatus> status;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CancellationListFilter(@JsonProperty("cancellation_id") List<Long> cancellationId,
            @JsonProperty("status") List<CancellationStatus> status) {
        this.cancellationId = cancellationId;
        this.status = status;
    }

    public List<Long> cancellationId() {
        return this.cancellationId;
    }

    public List<CancellationStatus> status() {
        return this.status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CancellationListFilter)) {
            return false;
        }
        CancellationListFilter other = (CancellationListFilter) obj;
        return java.util.Objects.equals(this.cancellationId, other.cancellationId)
                && java.util.Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cancellationId, this.status);
    }

    @Override
    public String toString() {
        return new StringBuilder("CancellationListFilter[")
                .append("cancellationId=").append(this.cancellationId)
                .append(", status=").append(this.status)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<Long> cancellationId;
        private List<CancellationStatus> status;

        public Builder cancellationId(List<Long> value) {
            this.cancellationId = value;
            return this;
        }

        public Builder status(List<CancellationStatus> value) {
            this.status = value;
            return this;
        }

        public CancellationListFilter build() {
            return new CancellationListFilter(cancellationId, status);
        }
    }
}
