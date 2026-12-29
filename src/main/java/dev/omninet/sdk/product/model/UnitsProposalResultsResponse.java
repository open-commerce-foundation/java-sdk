package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsProposalResultsResponse {

    @JsonProperty("results")
    private final List<UnitsProposalResultsUnitProposalResult> results;
    @JsonProperty("pagination")
    private final UnitsProposalResultsPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsProposalResultsResponse(
            @JsonProperty("results") List<UnitsProposalResultsUnitProposalResult> results,
            @JsonProperty("pagination") UnitsProposalResultsPaginationResult pagination) {
        this.results = results;
        this.pagination = pagination;
    }

    public List<UnitsProposalResultsUnitProposalResult> results() {
        return this.results;
    }

    public UnitsProposalResultsPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsProposalResultsResponse)) {
            return false;
        }
        UnitsProposalResultsResponse other = (UnitsProposalResultsResponse) obj;
        return java.util.Objects.equals(this.results, other.results)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsProposalResultsResponse[")
                .append("results=").append(this.results)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException("UnitsProposalResultsResponse.results is required");
        }
        if (results != null) {
            for (var item2 : results) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("UnitsProposalResultsResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<UnitsProposalResultsUnitProposalResult> results;
        private UnitsProposalResultsPaginationResult pagination;

        public Builder results(List<UnitsProposalResultsUnitProposalResult> value) {
            this.results = value;
            return this;
        }

        public Builder pagination(UnitsProposalResultsPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public UnitsProposalResultsResponse build() {
            return new UnitsProposalResultsResponse(results, pagination);
        }
    }
}
