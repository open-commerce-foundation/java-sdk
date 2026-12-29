package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsAddResponse {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("brand_add_proposal_id")
    private final String brandAddProposalId;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsAddResponse(@JsonProperty("request_key") String requestKey,
            @JsonProperty("brand_add_proposal_id") String brandAddProposalId,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("idempotent") Boolean idempotent) {
        this.requestKey = requestKey;
        this.brandAddProposalId = brandAddProposalId;
        this.createdAt = createdAt;
        this.idempotent = idempotent;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String brandAddProposalId() {
        return this.brandAddProposalId;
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
        if (!(obj instanceof BrandsAddResponse)) {
            return false;
        }
        BrandsAddResponse other = (BrandsAddResponse) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.brandAddProposalId, other.brandAddProposalId)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.brandAddProposalId, this.createdAt,
                this.idempotent);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsAddResponse[")
                .append("requestKey=").append(this.requestKey)
                .append(", brandAddProposalId=").append(this.brandAddProposalId)
                .append(", createdAt=").append(this.createdAt)
                .append(", idempotent=").append(this.idempotent)
                .append(']').toString();
    }

    public void validate() {
        if (brandAddProposalId == null) {
            throw new IllegalArgumentException("BrandsAddResponse.brandAddProposalId is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("BrandsAddResponse.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String brandAddProposalId;
        private OffsetDateTime createdAt;
        private Boolean idempotent;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder brandAddProposalId(String value) {
            this.brandAddProposalId = value;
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

        public BrandsAddResponse build() {
            return new BrandsAddResponse(requestKey, brandAddProposalId, createdAt, idempotent);
        }
    }
}
