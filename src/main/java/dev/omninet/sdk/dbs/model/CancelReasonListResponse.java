package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CancelReasonListResponse {

    @JsonProperty("reasons")
    private final List<CancelReasonListItem> reasons;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CancelReasonListResponse(@JsonProperty("reasons") List<CancelReasonListItem> reasons) {
        this.reasons = reasons;
    }

    public List<CancelReasonListItem> reasons() {
        return this.reasons;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CancelReasonListResponse)) {
            return false;
        }
        CancelReasonListResponse other = (CancelReasonListResponse) obj;
        return java.util.Objects.equals(this.reasons, other.reasons);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reasons);
    }

    @Override
    public String toString() {
        return new StringBuilder("CancelReasonListResponse[")
                .append("reasons=").append(this.reasons)
                .append(']').toString();
    }

    public void validate() {
        if (reasons == null) {
            throw new IllegalArgumentException("CancelReasonListResponse.reasons is required");
        }
        if (reasons != null) {
            for (var item2 : reasons) {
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

        private List<CancelReasonListItem> reasons;

        public Builder reasons(List<CancelReasonListItem> value) {
            this.reasons = value;
            return this;
        }

        public CancelReasonListResponse build() {
            return new CancelReasonListResponse(reasons);
        }
    }
}
