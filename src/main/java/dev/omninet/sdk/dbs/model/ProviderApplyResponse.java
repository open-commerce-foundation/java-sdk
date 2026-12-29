package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProviderApplyResponse {

    @JsonProperty("application_id")
    private final Long applicationId;
    @JsonProperty("provider_id")
    private final String providerId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("logo_url")
    private final String logoUrl;
    @JsonProperty("rights_basis")
    private final String rightsBasis;
    @JsonProperty("scope")
    private final ProviderScope scope;
    @JsonProperty("owner")
    private final ProviderOwner owner;
    @JsonProperty("status")
    private final ProviderApplicationStatus status;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;
    @JsonProperty("errors")
    private final List<ProviderApplyFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProviderApplyResponse(@JsonProperty("application_id") Long applicationId,
            @JsonProperty("provider_id") String providerId,
            @JsonProperty("name") String name,
            @JsonProperty("logo_url") String logoUrl,
            @JsonProperty("rights_basis") String rightsBasis,
            @JsonProperty("scope") ProviderScope scope,
            @JsonProperty("owner") ProviderOwner owner,
            @JsonProperty("status") ProviderApplicationStatus status,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt,
            @JsonProperty("errors") List<ProviderApplyFieldError> errors) {
        this.applicationId = applicationId;
        this.providerId = providerId;
        this.name = name;
        this.logoUrl = logoUrl;
        this.rightsBasis = rightsBasis;
        this.scope = scope;
        this.owner = owner;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.errors = errors;
    }

    public Long applicationId() {
        return this.applicationId;
    }

    public String providerId() {
        return this.providerId;
    }

    public String name() {
        return this.name;
    }

    public String logoUrl() {
        return this.logoUrl;
    }

    public String rightsBasis() {
        return this.rightsBasis;
    }

    public ProviderScope scope() {
        return this.scope;
    }

    public ProviderOwner owner() {
        return this.owner;
    }

    public ProviderApplicationStatus status() {
        return this.status;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    public List<ProviderApplyFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProviderApplyResponse)) {
            return false;
        }
        ProviderApplyResponse other = (ProviderApplyResponse) obj;
        return java.util.Objects.equals(this.applicationId, other.applicationId)
                && java.util.Objects.equals(this.providerId, other.providerId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.logoUrl, other.logoUrl)
                && java.util.Objects.equals(this.rightsBasis, other.rightsBasis)
                && java.util.Objects.equals(this.scope, other.scope)
                && java.util.Objects.equals(this.owner, other.owner)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.applicationId, this.providerId, this.name, this.logoUrl,
                this.rightsBasis, this.scope, this.owner, this.status, this.createdAt, this.updatedAt,
                this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProviderApplyResponse[")
                .append("applicationId=").append(this.applicationId)
                .append(", providerId=").append(this.providerId)
                .append(", name=").append(this.name)
                .append(", logoUrl=").append(this.logoUrl)
                .append(", rightsBasis=").append(this.rightsBasis)
                .append(", scope=").append(this.scope)
                .append(", owner=").append(this.owner)
                .append(", status=").append(this.status)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (providerId == null) {
            throw new IllegalArgumentException("ProviderApplyResponse.providerId is required");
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

        private Long applicationId;
        private String providerId;
        private String name;
        private String logoUrl;
        private String rightsBasis;
        private ProviderScope scope;
        private ProviderOwner owner;
        private ProviderApplicationStatus status;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;
        private List<ProviderApplyFieldError> errors;

        public Builder applicationId(Long value) {
            this.applicationId = value;
            return this;
        }

        public Builder providerId(String value) {
            this.providerId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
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

        public Builder scope(ProviderScope value) {
            this.scope = value;
            return this;
        }

        public Builder owner(ProviderOwner value) {
            this.owner = value;
            return this;
        }

        public Builder status(ProviderApplicationStatus value) {
            this.status = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public Builder updatedAt(OffsetDateTime value) {
            this.updatedAt = value;
            return this;
        }

        public Builder errors(List<ProviderApplyFieldError> value) {
            this.errors = value;
            return this;
        }

        public ProviderApplyResponse build() {
            return new ProviderApplyResponse(applicationId, providerId, name, logoUrl, rightsBasis, scope,
                    owner, status, createdAt, updatedAt, errors);
        }
    }
}
