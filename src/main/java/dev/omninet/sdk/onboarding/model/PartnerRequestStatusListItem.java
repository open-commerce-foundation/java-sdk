package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerRequestStatusListItem {

    @JsonProperty("request_id")
    private final String requestId;
    @JsonProperty("status")
    private final PartnerRequestStatus status;
    @JsonProperty("legal_entity_id")
    private final String legalEntityId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerRequestStatusListItem(@JsonProperty("request_id") String requestId,
            @JsonProperty("status") PartnerRequestStatus status,
            @JsonProperty("legal_entity_id") String legalEntityId) {
        this.requestId = requestId;
        this.status = status;
        this.legalEntityId = legalEntityId;
    }

    public String requestId() {
        return this.requestId;
    }

    public PartnerRequestStatus status() {
        return this.status;
    }

    public String legalEntityId() {
        return this.legalEntityId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerRequestStatusListItem)) {
            return false;
        }
        PartnerRequestStatusListItem other = (PartnerRequestStatusListItem) obj;
        return java.util.Objects.equals(this.requestId, other.requestId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.legalEntityId, other.legalEntityId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestId, this.status, this.legalEntityId);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerRequestStatusListItem[")
                .append("requestId=").append(this.requestId)
                .append(", status=").append(this.status)
                .append(", legalEntityId=").append(this.legalEntityId)
                .append(']').toString();
    }

    public void validate() {
        if (requestId == null) {
            throw new IllegalArgumentException("PartnerRequestStatusListItem.requestId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("PartnerRequestStatusListItem.status is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestId;
        private PartnerRequestStatus status;
        private String legalEntityId;

        public Builder requestId(String value) {
            this.requestId = value;
            return this;
        }

        public Builder status(PartnerRequestStatus value) {
            this.status = value;
            return this;
        }

        public Builder legalEntityId(String value) {
            this.legalEntityId = value;
            return this;
        }

        public PartnerRequestStatusListItem build() {
            return new PartnerRequestStatusListItem(requestId, status, legalEntityId);
        }
    }
}
