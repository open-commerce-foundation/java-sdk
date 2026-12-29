package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportGetResponse {

    @JsonProperty("report_id")
    private final String reportId;
    @JsonProperty("period_from")
    private final String periodFrom;
    @JsonProperty("period_to")
    private final String periodTo;
    @JsonProperty("scheme")
    private final ReportScheme scheme;
    @JsonProperty("state")
    private final ReportState state;
    @JsonProperty("state_changed_at")
    private final OffsetDateTime stateChangedAt;
    @JsonProperty("auto_approve_at")
    private final OffsetDateTime autoApproveAt;
    @JsonProperty("payments")
    private final List<Payment> payments;
    @JsonProperty("amount")
    private final Money amount;
    @JsonProperty("status_history")
    private final List<StatusHistoryItem> statusHistory;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportGetResponse(@JsonProperty("report_id") String reportId,
            @JsonProperty("period_from") String periodFrom,
            @JsonProperty("period_to") String periodTo,
            @JsonProperty("scheme") ReportScheme scheme,
            @JsonProperty("state") ReportState state,
            @JsonProperty("state_changed_at") OffsetDateTime stateChangedAt,
            @JsonProperty("auto_approve_at") OffsetDateTime autoApproveAt,
            @JsonProperty("payments") List<Payment> payments,
            @JsonProperty("amount") Money amount,
            @JsonProperty("status_history") List<StatusHistoryItem> statusHistory) {
        this.reportId = reportId;
        this.periodFrom = periodFrom;
        this.periodTo = periodTo;
        this.scheme = scheme;
        this.state = state;
        this.stateChangedAt = stateChangedAt;
        this.autoApproveAt = autoApproveAt;
        this.payments = payments;
        this.amount = amount;
        this.statusHistory = statusHistory;
    }

    public String reportId() {
        return this.reportId;
    }

    public String periodFrom() {
        return this.periodFrom;
    }

    public String periodTo() {
        return this.periodTo;
    }

    public ReportScheme scheme() {
        return this.scheme;
    }

    public ReportState state() {
        return this.state;
    }

    public OffsetDateTime stateChangedAt() {
        return this.stateChangedAt;
    }

    public OffsetDateTime autoApproveAt() {
        return this.autoApproveAt;
    }

    public List<Payment> payments() {
        return this.payments;
    }

    public Money amount() {
        return this.amount;
    }

    public List<StatusHistoryItem> statusHistory() {
        return this.statusHistory;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportGetResponse)) {
            return false;
        }
        ReportGetResponse other = (ReportGetResponse) obj;
        return java.util.Objects.equals(this.reportId, other.reportId)
                && java.util.Objects.equals(this.periodFrom, other.periodFrom)
                && java.util.Objects.equals(this.periodTo, other.periodTo)
                && java.util.Objects.equals(this.scheme, other.scheme)
                && java.util.Objects.equals(this.state, other.state)
                && java.util.Objects.equals(this.stateChangedAt, other.stateChangedAt)
                && java.util.Objects.equals(this.autoApproveAt, other.autoApproveAt)
                && java.util.Objects.equals(this.payments, other.payments)
                && java.util.Objects.equals(this.amount, other.amount)
                && java.util.Objects.equals(this.statusHistory, other.statusHistory);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reportId, this.periodFrom, this.periodTo, this.scheme, this.state,
                this.stateChangedAt, this.autoApproveAt, this.payments, this.amount, this.statusHistory);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportGetResponse[")
                .append("reportId=").append(this.reportId)
                .append(", periodFrom=").append(this.periodFrom)
                .append(", periodTo=").append(this.periodTo)
                .append(", scheme=").append(this.scheme)
                .append(", state=").append(this.state)
                .append(", stateChangedAt=").append(this.stateChangedAt)
                .append(", autoApproveAt=").append(this.autoApproveAt)
                .append(", payments=").append(this.payments)
                .append(", amount=").append(this.amount)
                .append(", statusHistory=").append(this.statusHistory)
                .append(']').toString();
    }

    public void validate() {
        if (reportId == null) {
            throw new IllegalArgumentException("ReportGetResponse.reportId is required");
        }

        if (periodFrom == null) {
            throw new IllegalArgumentException("ReportGetResponse.periodFrom is required");
        }

        if (periodTo == null) {
            throw new IllegalArgumentException("ReportGetResponse.periodTo is required");
        }

        if (scheme == null) {
            throw new IllegalArgumentException("ReportGetResponse.scheme is required");
        }

        if (state == null) {
            throw new IllegalArgumentException("ReportGetResponse.state is required");
        }

        if (stateChangedAt == null) {
            throw new IllegalArgumentException("ReportGetResponse.stateChangedAt is required");
        }

        if (payments != null) {
            for (var item2 : payments) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (amount == null) {
            throw new IllegalArgumentException("ReportGetResponse.amount is required");
        }
        if (amount != null) {
            amount.validate();
        }

        if (statusHistory == null) {
            throw new IllegalArgumentException("ReportGetResponse.statusHistory is required");
        }
        if (statusHistory != null) {
            for (var item2 : statusHistory) {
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

        private String reportId;
        private String periodFrom;
        private String periodTo;
        private ReportScheme scheme;
        private ReportState state;
        private OffsetDateTime stateChangedAt;
        private OffsetDateTime autoApproveAt;
        private List<Payment> payments;
        private Money amount;
        private List<StatusHistoryItem> statusHistory;

        public Builder reportId(String value) {
            this.reportId = value;
            return this;
        }

        public Builder periodFrom(String value) {
            this.periodFrom = value;
            return this;
        }

        public Builder periodTo(String value) {
            this.periodTo = value;
            return this;
        }

        public Builder scheme(ReportScheme value) {
            this.scheme = value;
            return this;
        }

        public Builder state(ReportState value) {
            this.state = value;
            return this;
        }

        public Builder stateChangedAt(OffsetDateTime value) {
            this.stateChangedAt = value;
            return this;
        }

        public Builder autoApproveAt(OffsetDateTime value) {
            this.autoApproveAt = value;
            return this;
        }

        public Builder payments(List<Payment> value) {
            this.payments = value;
            return this;
        }

        public Builder amount(Money value) {
            this.amount = value;
            return this;
        }

        public Builder statusHistory(List<StatusHistoryItem> value) {
            this.statusHistory = value;
            return this;
        }

        public ReportGetResponse build() {
            return new ReportGetResponse(reportId, periodFrom, periodTo, scheme, state, stateChangedAt,
                    autoApproveAt, payments, amount, statusHistory);
        }
    }
}
