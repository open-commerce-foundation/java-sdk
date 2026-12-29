package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerCredentials {

    @JsonProperty("api_token")
    private final String apiToken;
    @JsonProperty("expires_at")
    private final OffsetDateTime expiresAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerCredentials(@JsonProperty("api_token") String apiToken,
            @JsonProperty("expires_at") OffsetDateTime expiresAt) {
        this.apiToken = apiToken;
        this.expiresAt = expiresAt;
    }

    public String apiToken() {
        return this.apiToken;
    }

    public OffsetDateTime expiresAt() {
        return this.expiresAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerCredentials)) {
            return false;
        }
        PartnerCredentials other = (PartnerCredentials) obj;
        return java.util.Objects.equals(this.apiToken, other.apiToken)
                && java.util.Objects.equals(this.expiresAt, other.expiresAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.apiToken, this.expiresAt);
    }

    public void validate() {
        if (apiToken == null) {
            throw new IllegalArgumentException("PartnerCredentials.apiToken is required");
        }
    }

    @Override
    public String toString() {
        return "PartnerCredentials[REDACTED]";
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String apiToken;
        private OffsetDateTime expiresAt;

        public Builder apiToken(String value) {
            this.apiToken = value;
            return this;
        }

        public Builder expiresAt(OffsetDateTime value) {
            this.expiresAt = value;
            return this;
        }

        public PartnerCredentials build() {
            return new PartnerCredentials(apiToken, expiresAt);
        }
    }
}
