package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProviderApplicationListResponse {

    @JsonProperty("applications")
    private final List<ProviderApplicationListItem> applications;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProviderApplicationListResponse(
            @JsonProperty("applications") List<ProviderApplicationListItem> applications,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.applications = applications;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<ProviderApplicationListItem> applications() {
        return this.applications;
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
        if (!(obj instanceof ProviderApplicationListResponse)) {
            return false;
        }
        ProviderApplicationListResponse other = (ProviderApplicationListResponse) obj;
        return java.util.Objects.equals(this.applications, other.applications)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.applications, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProviderApplicationListResponse[")
                .append("applications=").append(this.applications)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (applications == null) {
            throw new IllegalArgumentException("ProviderApplicationListResponse.applications is required");
        }
        if (applications != null) {
            for (var item2 : applications) {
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

        private List<ProviderApplicationListItem> applications;
        private String nextCursor;
        private Long total;

        public Builder applications(List<ProviderApplicationListItem> value) {
            this.applications = value;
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

        public ProviderApplicationListResponse build() {
            return new ProviderApplicationListResponse(applications, nextCursor, total);
        }
    }
}
