package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProviderListFilter {

    @JsonProperty("provider_id")
    private final List<String> providerId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("scope")
    private final List<ProviderScope> scope;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProviderListFilter(@JsonProperty("provider_id") List<String> providerId,
            @JsonProperty("name") String name,
            @JsonProperty("scope") List<ProviderScope> scope) {
        this.providerId = providerId;
        this.name = name;
        this.scope = scope;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProviderListFilter)) {
            return false;
        }
        ProviderListFilter other = (ProviderListFilter) obj;
        return java.util.Objects.equals(this.providerId, other.providerId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.scope, other.scope);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.providerId, this.name, this.scope);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProviderListFilter[")
                .append("providerId=").append(this.providerId)
                .append(", name=").append(this.name)
                .append(", scope=").append(this.scope)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> providerId;
        private String name;
        private List<ProviderScope> scope;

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

        public ProviderListFilter build() {
            return new ProviderListFilter(providerId, name, scope);
        }
    }
}
