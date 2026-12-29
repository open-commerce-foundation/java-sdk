package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProviderListResponse {

    @JsonProperty("providers")
    private final List<ProviderListItem> providers;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProviderListResponse(@JsonProperty("providers") List<ProviderListItem> providers,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.providers = providers;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<ProviderListItem> providers() {
        return this.providers;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Long total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProviderListResponse)) {
            return false;
        }
        ProviderListResponse other = (ProviderListResponse) obj;
        return java.util.Objects.equals(this.providers, other.providers)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.providers, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProviderListResponse[")
                .append("providers=").append(this.providers)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (providers == null) {
            throw new IllegalArgumentException("ProviderListResponse.providers is required");
        }
        if (providers != null) {
            for (var item2 : providers) {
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

        private List<ProviderListItem> providers;
        private String nextCursor;
        private Long total;

        public Builder providers(List<ProviderListItem> value) {
            this.providers = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public ProviderListResponse build() {
            return new ProviderListResponse(providers, nextCursor, total);
        }
    }
}
