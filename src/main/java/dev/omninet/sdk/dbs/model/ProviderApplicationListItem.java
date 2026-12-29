package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProviderApplicationListItem {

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
    @JsonProperty("comment")
    private final String comment;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProviderApplicationListItem(@JsonProperty("application_id") Long applicationId,
            @JsonProperty("provider_id") String providerId,
            @JsonProperty("name") String name,
            @JsonProperty("logo_url") String logoUrl,
            @JsonProperty("rights_basis") String rightsBasis,
            @JsonProperty("scope") ProviderScope scope,
            @JsonProperty("owner") ProviderOwner owner,
            @JsonProperty("status") ProviderApplicationStatus status,
            @JsonProperty("comment") String comment,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt) {
        this.applicationId = applicationId;
        this.providerId = providerId;
        this.name = name;
        this.logoUrl = logoUrl;
        this.rightsBasis = rightsBasis;
        this.scope = scope;
        this.owner = owner;
        this.status = status;
        this.comment = comment;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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

    public String comment() {
        return this.comment;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProviderApplicationListItem)) {
            return false;
        }
        ProviderApplicationListItem other = (ProviderApplicationListItem) obj;
        return java.util.Objects.equals(this.applicationId, other.applicationId)
                && java.util.Objects.equals(this.providerId, other.providerId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.logoUrl, other.logoUrl)
                && java.util.Objects.equals(this.rightsBasis, other.rightsBasis)
                && java.util.Objects.equals(this.scope, other.scope)
                && java.util.Objects.equals(this.owner, other.owner)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.comment, other.comment)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.applicationId, this.providerId, this.name, this.logoUrl,
                this.rightsBasis, this.scope, this.owner, this.status, this.comment, this.createdAt,
                this.updatedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProviderApplicationListItem[")
                .append("applicationId=").append(this.applicationId)
                .append(", providerId=").append(this.providerId)
                .append(", name=").append(this.name)
                .append(", logoUrl=").append(this.logoUrl)
                .append(", rightsBasis=").append(this.rightsBasis)
                .append(", scope=").append(this.scope)
                .append(", owner=").append(this.owner)
                .append(", status=").append(this.status)
                .append(", comment=").append(this.comment)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(']').toString();
    }

    public void validate() {
        if (applicationId == null) {
            throw new IllegalArgumentException("ProviderApplicationListItem.applicationId is required");
        }

        if (providerId == null) {
            throw new IllegalArgumentException("ProviderApplicationListItem.providerId is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("ProviderApplicationListItem.name is required");
        }

        if (logoUrl == null) {
            throw new IllegalArgumentException("ProviderApplicationListItem.logoUrl is required");
        }

        if (scope == null) {
            throw new IllegalArgumentException("ProviderApplicationListItem.scope is required");
        }

        if (owner == null) {
            throw new IllegalArgumentException("ProviderApplicationListItem.owner is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("ProviderApplicationListItem.status is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("ProviderApplicationListItem.createdAt is required");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("ProviderApplicationListItem.updatedAt is required");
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
        private String comment;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;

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

        public Builder comment(String value) {
            this.comment = value;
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

        public ProviderApplicationListItem build() {
            return new ProviderApplicationListItem(applicationId, providerId, name, logoUrl, rightsBasis,
                    scope, owner, status, comment, createdAt, updatedAt);
        }
    }
}
