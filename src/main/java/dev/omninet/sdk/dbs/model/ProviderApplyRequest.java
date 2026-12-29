package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProviderApplyRequest {

    @JsonProperty("provider_id")
    private final String providerId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("scope")
    private final ProviderScope scope;
    @JsonProperty("logo_url")
    private final String logoUrl;
    @JsonProperty("rights_basis")
    private final String rightsBasis;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProviderApplyRequest(@JsonProperty("provider_id") String providerId,
            @JsonProperty("name") String name,
            @JsonProperty("scope") ProviderScope scope,
            @JsonProperty("logo_url") String logoUrl,
            @JsonProperty("rights_basis") String rightsBasis) {
        this.providerId = providerId;
        this.name = name;
        this.scope = scope;
        this.logoUrl = logoUrl;
        this.rightsBasis = rightsBasis;
    }

    public String providerId() {
        return this.providerId;
    }

    public String name() {
        return this.name;
    }

    public ProviderScope scope() {
        return this.scope;
    }

    public String logoUrl() {
        return this.logoUrl;
    }

    public String rightsBasis() {
        return this.rightsBasis;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProviderApplyRequest)) {
            return false;
        }
        ProviderApplyRequest other = (ProviderApplyRequest) obj;
        return java.util.Objects.equals(this.providerId, other.providerId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.scope, other.scope)
                && java.util.Objects.equals(this.logoUrl, other.logoUrl)
                && java.util.Objects.equals(this.rightsBasis, other.rightsBasis);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.providerId, this.name, this.scope, this.logoUrl, this.rightsBasis);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProviderApplyRequest[")
                .append("providerId=").append(this.providerId)
                .append(", name=").append(this.name)
                .append(", scope=").append(this.scope)
                .append(", logoUrl=").append(this.logoUrl)
                .append(", rightsBasis=").append(this.rightsBasis)
                .append(']').toString();
    }

    private static final java.util.regex.Pattern PATTERN_0 = java.util.regex.Pattern
            .compile("^[A-Z][A-Z0-9_]{1,31}$");

    public void validate() {
        if (providerId == null) {
            throw new IllegalArgumentException("ProviderApplyRequest.providerId is required");
        }
        if (providerId != null && providerId.codePointCount(0, providerId.length()) < 2) {
            throw new IllegalArgumentException("providerId minLength 2");
        }
        if (providerId != null && providerId.codePointCount(0, providerId.length()) > 32) {
            throw new IllegalArgumentException("providerId maxLength 32");
        }
        if (providerId != null && !PATTERN_0.matcher(providerId).find()) {
            throw new IllegalArgumentException("providerId pattern");
        }

        if (name == null) {
            throw new IllegalArgumentException("ProviderApplyRequest.name is required");
        }
        if (name != null && name.codePointCount(0, name.length()) > 64) {
            throw new IllegalArgumentException("name maxLength 64");
        }

        if (scope == null) {
            throw new IllegalArgumentException("ProviderApplyRequest.scope is required");
        }

        if (logoUrl == null) {
            throw new IllegalArgumentException("ProviderApplyRequest.logoUrl is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String providerId;
        private String name;
        private ProviderScope scope;
        private String logoUrl;
        private String rightsBasis;

        public Builder providerId(String value) {
            this.providerId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder scope(ProviderScope value) {
            this.scope = value;
            return this;
        }

        public Builder logoUrl(String value) {
            this.logoUrl = value;
            return this;
        }

        public Builder rightsBasis(String value) {
            this.rightsBasis = value;
            return this;
        }

        public ProviderApplyRequest build() {
            return new ProviderApplyRequest(providerId, name, scope, logoUrl, rightsBasis);
        }
    }
}
