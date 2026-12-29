package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerRequestStatusListResponse {

    @JsonProperty("requests")
    private final List<PartnerRequestStatusListItem> requests;
    @JsonProperty("limit")
    private final Integer limit;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerRequestStatusListResponse(
            @JsonProperty("requests") List<PartnerRequestStatusListItem> requests,
            @JsonProperty("limit") Integer limit,
            @JsonProperty("next_cursor") String nextCursor) {
        this.requests = requests;
        this.limit = limit;
        this.nextCursor = nextCursor;
    }

    public List<PartnerRequestStatusListItem> requests() {
        return this.requests;
    }

    public Integer limit() {
        return this.limit;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerRequestStatusListResponse)) {
            return false;
        }
        PartnerRequestStatusListResponse other = (PartnerRequestStatusListResponse) obj;
        return java.util.Objects.equals(this.requests, other.requests)
                && java.util.Objects.equals(this.limit, other.limit)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requests, this.limit, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerRequestStatusListResponse[")
                .append("requests=").append(this.requests)
                .append(", limit=").append(this.limit)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
        if (requests == null) {
            throw new IllegalArgumentException("PartnerRequestStatusListResponse.requests is required");
        }
        if (requests != null) {
            for (var item2 : requests) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (limit == null) {
            throw new IllegalArgumentException("PartnerRequestStatusListResponse.limit is required");
        }
        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("limit minimum 1");
        }
        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_1) > 0) {
            throw new IllegalArgumentException("limit maximum 300");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<PartnerRequestStatusListItem> requests;
        private Integer limit;
        private String nextCursor;

        public Builder requests(List<PartnerRequestStatusListItem> value) {
            this.requests = value;
            return this;
        }

        public Builder limit(Integer value) {
            this.limit = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public PartnerRequestStatusListResponse build() {
            return new PartnerRequestStatusListResponse(requests, limit, nextCursor);
        }
    }
}
