package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposeResponse {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("attribute_set_proposal_id")
    private final String attributeSetProposalId;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposeResponse(@JsonProperty("request_key") String requestKey,
            @JsonProperty("attribute_set_proposal_id") String attributeSetProposalId,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("idempotent") Boolean idempotent) {
        this.requestKey = requestKey;
        this.attributeSetProposalId = attributeSetProposalId;
        this.createdAt = createdAt;
        this.idempotent = idempotent;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String attributeSetProposalId() {
        return this.attributeSetProposalId;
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
        if (!(obj instanceof AttributesProposeResponse)) {
            return false;
        }
        AttributesProposeResponse other = (AttributesProposeResponse) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.attributeSetProposalId, other.attributeSetProposalId)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.attributeSetProposalId, this.createdAt,
                this.idempotent);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposeResponse[")
                .append("requestKey=").append(this.requestKey)
                .append(", attributeSetProposalId=").append(this.attributeSetProposalId)
                .append(", createdAt=").append(this.createdAt)
                .append(", idempotent=").append(this.idempotent)
                .append(']').toString();
    }

    public void validate() {
        if (attributeSetProposalId == null) {
            throw new IllegalArgumentException(
                    "AttributesProposeResponse.attributeSetProposalId is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("AttributesProposeResponse.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String attributeSetProposalId;
        private OffsetDateTime createdAt;
        private Boolean idempotent;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder attributeSetProposalId(String value) {
            this.attributeSetProposalId = value;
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

        public AttributesProposeResponse build() {
            return new AttributesProposeResponse(requestKey, attributeSetProposalId, createdAt, idempotent);
        }
    }
}
