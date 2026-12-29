package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProviderApplicationListFilter {

    @JsonProperty("application_id")
    private final List<Long> applicationId;
    @JsonProperty("provider_id")
    private final List<String> providerId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("scope")
    private final List<ProviderScope> scope;
    @JsonProperty("status")
    private final List<ProviderApplicationStatus> status;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProviderApplicationListFilter(@JsonProperty("application_id") List<Long> applicationId,
            @JsonProperty("provider_id") List<String> providerId,
            @JsonProperty("name") String name,
            @JsonProperty("scope") List<ProviderScope> scope,
            @JsonProperty("status") List<ProviderApplicationStatus> status) {
        this.applicationId = applicationId;
        this.providerId = providerId;
        this.name = name;
        this.scope = scope;
        this.status = status;
    }

    public List<Long> applicationId() {
        return this.applicationId;
    }

    public List<String> providerId() {
        return this.providerId;
    }

    public String name() {
        return this.name;
    }

    public List<ProviderScope> scope() {
        return this.scope;
    }

    public List<ProviderApplicationStatus> status() {
        return this.status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProviderApplicationListFilter)) {
            return false;
        }
        ProviderApplicationListFilter other = (ProviderApplicationListFilter) obj;
        return java.util.Objects.equals(this.applicationId, other.applicationId)
                && java.util.Objects.equals(this.providerId, other.providerId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.scope, other.scope)
                && java.util.Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.applicationId, this.providerId, this.name, this.scope,
                this.status);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProviderApplicationListFilter[")
                .append("applicationId=").append(this.applicationId)
                .append(", providerId=").append(this.providerId)
                .append(", name=").append(this.name)
                .append(", scope=").append(this.scope)
                .append(", status=").append(this.status)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<Long> applicationId;
        private List<String> providerId;
        private String name;
        private List<ProviderScope> scope;
        private List<ProviderApplicationStatus> status;

        public Builder applicationId(List<Long> value) {
            this.applicationId = value;
            return this;
        }

        public Builder providerId(List<String> value) {
            this.providerId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder scope(List<ProviderScope> value) {
            this.scope = value;
            return this;
        }

        public Builder status(List<ProviderApplicationStatus> value) {
            this.status = value;
            return this;
        }

        public ProviderApplicationListFilter build() {
            return new ProviderApplicationListFilter(applicationId, providerId, name, scope, status);
        }
    }
}
