package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetProductCardSetResponse {

    @JsonProperty("request_id")
    private final String requestId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("cards_count")
    private final Long cardsCount;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetProductCardSetResponse(@JsonProperty("request_id") String requestId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("cards_count") Long cardsCount,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("idempotent") Boolean idempotent) {
        this.requestId = requestId;
        this.requestKey = requestKey;
        this.cardsCount = cardsCount;
        this.createdAt = createdAt;
        this.idempotent = idempotent;
    }

    public String requestId() {
        return this.requestId;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public Long cardsCount() {
        return this.cardsCount;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public Boolean idempotent() {
        return this.idempotent;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetProductCardSetResponse)) {
            return false;
        }
        ProductCardPhysicalSetProductCardSetResponse other = (ProductCardPhysicalSetProductCardSetResponse) obj;
        return java.util.Objects.equals(this.requestId, other.requestId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.cardsCount, other.cardsCount)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestId, this.requestKey, this.cardsCount, this.createdAt,
                this.idempotent);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetProductCardSetResponse[")
                .append("requestId=").append(this.requestId)
                .append(", requestKey=").append(this.requestKey)
                .append(", cardsCount=").append(this.cardsCount)
                .append(", createdAt=").append(this.createdAt)
                .append(", idempotent=").append(this.idempotent)
                .append(']').toString();
    }

    public void validate() {
        if (requestId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetProductCardSetResponse.requestId is required");
        }

        if (cardsCount == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetProductCardSetResponse.cardsCount is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetProductCardSetResponse.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestId;
        private String requestKey;
        private Long cardsCount;
        private OffsetDateTime createdAt;
        private Boolean idempotent;

        public Builder requestId(String value) {
            this.requestId = value;
            return this;
        }

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder cardsCount(Long value) {
            this.cardsCount = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public Builder idempotent(Boolean value) {
            this.idempotent = value;
            return this;
        }

        public ProductCardPhysicalSetProductCardSetResponse build() {
            return new ProductCardPhysicalSetProductCardSetResponse(requestId, requestKey, cardsCount,
                    createdAt, idempotent);
        }
    }
}
