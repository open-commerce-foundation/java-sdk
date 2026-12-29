package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonDeliveryOptionsCalculateResponse {

    @JsonProperty("idempotency_key")
    private final String idempotencyKey;
    @JsonProperty("expires_at")
    private final OffsetDateTime expiresAt;
    @JsonProperty("options")
    private final List<PolygonDeliveryOptionsCalculateOption> options;
    @JsonProperty("errors")
    private final List<PolygonDeliveryOptionsCalculateFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonDeliveryOptionsCalculateResponse(@JsonProperty("idempotency_key") String idempotencyKey,
            @JsonProperty("expires_at") OffsetDateTime expiresAt,
            @JsonProperty("options") List<PolygonDeliveryOptionsCalculateOption> options,
            @JsonProperty("errors") List<PolygonDeliveryOptionsCalculateFieldError> errors) {
        this.idempotencyKey = idempotencyKey;
        this.expiresAt = expiresAt;
        this.options = options;
        this.errors = errors;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    public OffsetDateTime expiresAt() {
        return this.expiresAt;
    }

    public List<PolygonDeliveryOptionsCalculateOption> options() {
        return this.options;
    }

    public List<PolygonDeliveryOptionsCalculateFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonDeliveryOptionsCalculateResponse)) {
            return false;
        }
        PolygonDeliveryOptionsCalculateResponse other = (PolygonDeliveryOptionsCalculateResponse) obj;
        return java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey)
                && java.util.Objects.equals(this.expiresAt, other.expiresAt)
                && java.util.Objects.equals(this.options, other.options)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.idempotencyKey, this.expiresAt, this.options, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonDeliveryOptionsCalculateResponse[")
                .append("idempotencyKey=").append(this.idempotencyKey)
                .append(", expiresAt=").append(this.expiresAt)
                .append(", options=").append(this.options)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (idempotencyKey == null) {
            throw new IllegalArgumentException(
                    "PolygonDeliveryOptionsCalculateResponse.idempotencyKey is required");
        }

        if (options != null) {
            for (var item2 : options) {
                if (item2 != null) {
                    item2.validate();
                }
            }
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

        private String idempotencyKey;
        private OffsetDateTime expiresAt;
        private List<PolygonDeliveryOptionsCalculateOption> options;
        private List<PolygonDeliveryOptionsCalculateFieldError> errors;

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public Builder expiresAt(OffsetDateTime value) {
            this.expiresAt = value;
            return this;
        }

        public Builder options(List<PolygonDeliveryOptionsCalculateOption> value) {
            this.options = value;
            return this;
        }

        public Builder errors(List<PolygonDeliveryOptionsCalculateFieldError> value) {
            this.errors = value;
            return this;
        }

        public PolygonDeliveryOptionsCalculateResponse build() {
            return new PolygonDeliveryOptionsCalculateResponse(idempotencyKey, expiresAt, options, errors);
        }
    }
}
