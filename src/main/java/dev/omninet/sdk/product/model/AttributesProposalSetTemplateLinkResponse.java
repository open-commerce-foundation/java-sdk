package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalSetTemplateLinkResponse {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("attribute_set_template_link_proposal_id")
    private final String attributeSetTemplateLinkProposalId;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalSetTemplateLinkResponse(@JsonProperty("request_key") String requestKey,
            @JsonProperty("attribute_set_template_link_proposal_id") String attributeSetTemplateLinkProposalId,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("idempotent") Boolean idempotent) {
        this.requestKey = requestKey;
        this.attributeSetTemplateLinkProposalId = attributeSetTemplateLinkProposalId;
        this.createdAt = createdAt;
        this.idempotent = idempotent;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String attributeSetTemplateLinkProposalId() {
        return this.attributeSetTemplateLinkProposalId;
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
        if (!(obj instanceof AttributesProposalSetTemplateLinkResponse)) {
            return false;
        }
        AttributesProposalSetTemplateLinkResponse other = (AttributesProposalSetTemplateLinkResponse) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.attributeSetTemplateLinkProposalId,
                        other.attributeSetTemplateLinkProposalId)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.attributeSetTemplateLinkProposalId,
                this.createdAt, this.idempotent);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalSetTemplateLinkResponse[")
                .append("requestKey=").append(this.requestKey)
                .append(", attributeSetTemplateLinkProposalId=")
                .append(this.attributeSetTemplateLinkProposalId)
                .append(", createdAt=").append(this.createdAt)
                .append(", idempotent=").append(this.idempotent)
                .append(']').toString();
    }

    public void validate() {
        if (attributeSetTemplateLinkProposalId == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResponse.attributeSetTemplateLinkProposalId is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResponse.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String attributeSetTemplateLinkProposalId;
        private OffsetDateTime createdAt;
        private Boolean idempotent;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder attributeSetTemplateLinkProposalId(String value) {
            this.attributeSetTemplateLinkProposalId = value;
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

        public AttributesProposalSetTemplateLinkResponse build() {
            return new AttributesProposalSetTemplateLinkResponse(requestKey,
                    attributeSetTemplateLinkProposalId, createdAt, idempotent);
        }
    }
}
