package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerCredentialsGetResponse {

    @JsonProperty("credentials")
    private final PartnerCredentials credentials;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerCredentialsGetResponse(@JsonProperty("credentials") PartnerCredentials credentials) {
        this.credentials = credentials;
    }

    public PartnerCredentials credentials() {
        return this.credentials;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerCredentialsGetResponse)) {
            return false;
        }
        PartnerCredentialsGetResponse other = (PartnerCredentialsGetResponse) obj;
        return java.util.Objects.equals(this.credentials, other.credentials);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.credentials);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerCredentialsGetResponse[")
                .append("credentials=").append(this.credentials)
                .append(']').toString();
    }

    public void validate() {
        if (credentials == null) {
            throw new IllegalArgumentException("PartnerCredentialsGetResponse.credentials is required");
        }
        if (credentials != null) {
            credentials.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private PartnerCredentials credentials;

        public Builder credentials(PartnerCredentials value) {
            this.credentials = value;
            return this;
        }

        public PartnerCredentialsGetResponse build() {
            return new PartnerCredentialsGetResponse(credentials);
        }
    }
}
