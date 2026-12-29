package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CancellationUpdateResponse {

    @JsonProperty("cancellation_id")
    private final Long cancellationId;
    @JsonProperty("status")
    private final CancellationStatus status;
    @JsonProperty("errors")
    private final List<CancellationUpdateFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CancellationUpdateResponse(@JsonProperty("cancellation_id") Long cancellationId,
            @JsonProperty("status") CancellationStatus status,
            @JsonProperty("errors") List<CancellationUpdateFieldError> errors) {
        this.cancellationId = cancellationId;
        this.status = status;
        this.errors = errors;
    }

    public Long cancellationId() {
        return this.cancellationId;
    }

    public CancellationStatus status() {
        return this.status;
    }

    public List<CancellationUpdateFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CancellationUpdateResponse)) {
            return false;
        }
        CancellationUpdateResponse other = (CancellationUpdateResponse) obj;
        return java.util.Objects.equals(this.cancellationId, other.cancellationId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cancellationId, this.status, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("CancellationUpdateResponse[")
                .append("cancellationId=").append(this.cancellationId)
                .append(", status=").append(this.status)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (cancellationId == null) {
            throw new IllegalArgumentException("CancellationUpdateResponse.cancellationId is required");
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

        private Long cancellationId;
        private CancellationStatus status;
        private List<CancellationUpdateFieldError> errors;

        public Builder cancellationId(Long value) {
            this.cancellationId = value;
            return this;
        }

        public Builder status(CancellationStatus value) {
            this.status = value;
            return this;
        }

        public Builder errors(List<CancellationUpdateFieldError> value) {
            this.errors = value;
            return this;
        }

        public CancellationUpdateResponse build() {
            return new CancellationUpdateResponse(cancellationId, status, errors);
        }
    }
}
