package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProviderListItem {

    @JsonProperty("provider_id")
    private final String providerId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("logo_url")
    private final String logoUrl;
    @JsonProperty("owner")
    private final ProviderOwner owner;
    @JsonProperty("scope")
    private final ProviderScope scope;
    @JsonProperty("status")
    private final ProviderApplicationStatus status;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProviderListItem(@JsonProperty("provider_id") String providerId,
            @JsonProperty("name") String name,
            @JsonProperty("logo_url") String logoUrl,
            @JsonProperty("owner") ProviderOwner owner,
            @JsonProperty("scope") ProviderScope scope,
            @JsonProperty("status") ProviderApplicationStatus status) {
        this.providerId = providerId;
        this.name = name;
        this.logoUrl = logoUrl;
        this.owner = owner;
        this.scope = scope;
        this.status = status;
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

    public ProviderOwner owner() {
        return this.owner;
    }

    public ProviderScope scope() {
        return this.scope;
    }

    public ProviderApplicationStatus status() {
        return this.status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProviderListItem)) {
            return false;
        }
        ProviderListItem other = (ProviderListItem) obj;
        return java.util.Objects.equals(this.providerId, other.providerId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.logoUrl, other.logoUrl)
                && java.util.Objects.equals(this.owner, other.owner)
                && java.util.Objects.equals(this.scope, other.scope)
                && java.util.Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.providerId, this.name, this.logoUrl, this.owner, this.scope,
                this.status);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProviderListItem[")
                .append("providerId=").append(this.providerId)
                .append(", name=").append(this.name)
                .append(", logoUrl=").append(this.logoUrl)
                .append(", owner=").append(this.owner)
                .append(", scope=").append(this.scope)
                .append(", status=").append(this.status)
                .append(']').toString();
    }

    public void validate() {
        if (providerId == null) {
            throw new IllegalArgumentException("ProviderListItem.providerId is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("ProviderListItem.name is required");
        }
        if (name != null && name.codePointCount(0, name.length()) > 64) {
            throw new IllegalArgumentException("name maxLength 64");
        }

        if (logoUrl == null) {
            throw new IllegalArgumentException("ProviderListItem.logoUrl is required");
        }

        if (owner == null) {
            throw new IllegalArgumentException("ProviderListItem.owner is required");
        }

        if (scope == null) {
            throw new IllegalArgumentException("ProviderListItem.scope is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("ProviderListItem.status is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String providerId;
        private String name;
        private String logoUrl;
        private ProviderOwner owner;
        private ProviderScope scope;
        private ProviderApplicationStatus status;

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

        public Builder owner(ProviderOwner value) {
            this.owner = value;
            return this;
        }

        public Builder scope(ProviderScope value) {
            this.scope = value;
            return this;
        }

        public Builder status(ProviderApplicationStatus value) {
            this.status = value;
            return this;
        }

        public ProviderListItem build() {
            return new ProviderListItem(providerId, name, logoUrl, owner, scope, status);
        }
    }
}
