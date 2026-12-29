package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerOnboardingCreateResponse {

    @JsonProperty("request_id")
    private final String requestId;
    @JsonProperty("status")
    private final PartnerRequestStatus status;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerOnboardingCreateResponse(@JsonProperty("request_id") String requestId,
            @JsonProperty("status") PartnerRequestStatus status) {
        this.requestId = requestId;
        this.status = status;
    }

    public String requestId() {
        return this.requestId;
    }

    public PartnerRequestStatus status() {
        return this.status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerOnboardingCreateResponse)) {
            return false;
        }
        PartnerOnboardingCreateResponse other = (PartnerOnboardingCreateResponse) obj;
        return java.util.Objects.equals(this.requestId, other.requestId)
                && java.util.Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestId, this.status);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerOnboardingCreateResponse[")
                .append("requestId=").append(this.requestId)
                .append(", status=").append(this.status)
                .append(']').toString();
    }

    public void validate() {
        if (requestId == null) {
            throw new IllegalArgumentException("PartnerOnboardingCreateResponse.requestId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("PartnerOnboardingCreateResponse.status is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestId;
        private PartnerRequestStatus status;

        public Builder requestId(String value) {
            this.requestId = value;
            return this;
        }

        public Builder status(PartnerRequestStatus value) {
            this.status = value;
            return this;
        }

        public PartnerOnboardingCreateResponse build() {
            return new PartnerOnboardingCreateResponse(requestId, status);
        }
    }
}
