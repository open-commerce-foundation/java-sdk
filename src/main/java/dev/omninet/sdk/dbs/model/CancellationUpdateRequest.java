package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CancellationUpdateRequest {

    @JsonProperty("cancellation_id")
    private final Long cancellationId;
    @JsonProperty("status")
    private final CancellationStatus status;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CancellationUpdateRequest(@JsonProperty("cancellation_id") Long cancellationId,
            @JsonProperty("status") CancellationStatus status,
            @JsonProperty("comment") String comment) {
        this.cancellationId = cancellationId;
        this.status = status;
        this.comment = comment;
    }

    public Long cancellationId() {
        return this.cancellationId;
    }

    public CancellationStatus status() {
        return this.status;
    }

    public String comment() {
        return this.comment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CancellationUpdateRequest)) {
            return false;
        }
        CancellationUpdateRequest other = (CancellationUpdateRequest) obj;
        return java.util.Objects.equals(this.cancellationId, other.cancellationId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cancellationId, this.status, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("CancellationUpdateRequest[")
                .append("cancellationId=").append(this.cancellationId)
                .append(", status=").append(this.status)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
        if (cancellationId == null) {
            throw new IllegalArgumentException("CancellationUpdateRequest.cancellationId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("CancellationUpdateRequest.status is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long cancellationId;
        private CancellationStatus status;
        private String comment;

        public Builder cancellationId(Long value) {
            this.cancellationId = value;
            return this;
        }

        public Builder status(CancellationStatus value) {
            this.status = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public CancellationUpdateRequest build() {
            return new CancellationUpdateRequest(cancellationId, status, comment);
        }
    }
}
