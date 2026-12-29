package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StatusHistoryItem {

    @JsonProperty("at")
    private final OffsetDateTime at;
    @JsonProperty("from_state")
    private final ReportStateValue fromState;
    @JsonProperty("to_state")
    private final ReportStateValue toState;
    @JsonProperty("actor")
    private final StatusActor actor;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StatusHistoryItem(@JsonProperty("at") OffsetDateTime at,
            @JsonProperty("from_state") ReportStateValue fromState,
            @JsonProperty("to_state") ReportStateValue toState,
            @JsonProperty("actor") StatusActor actor,
            @JsonProperty("comment") String comment) {
        this.at = at;
        this.fromState = fromState;
        this.toState = toState;
        this.actor = actor;
        this.comment = comment;
    }

    public OffsetDateTime at() {
        return this.at;
    }

    public ReportStateValue fromState() {
        return this.fromState;
    }

    public ReportStateValue toState() {
        return this.toState;
    }

    public StatusActor actor() {
        return this.actor;
    }

    public String comment() {
        return this.comment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusHistoryItem)) {
            return false;
        }
        StatusHistoryItem other = (StatusHistoryItem) obj;
        return java.util.Objects.equals(this.at, other.at)
                && java.util.Objects.equals(this.fromState, other.fromState)
                && java.util.Objects.equals(this.toState, other.toState)
                && java.util.Objects.equals(this.actor, other.actor)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.at, this.fromState, this.toState, this.actor, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("StatusHistoryItem[")
                .append("at=").append(this.at)
                .append(", fromState=").append(this.fromState)
                .append(", toState=").append(this.toState)
                .append(", actor=").append(this.actor)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
        if (at == null) {
            throw new IllegalArgumentException("StatusHistoryItem.at is required");
        }

        if (fromState == null) {
            throw new IllegalArgumentException("StatusHistoryItem.fromState is required");
        }

        if (toState == null) {
            throw new IllegalArgumentException("StatusHistoryItem.toState is required");
        }

        if (actor == null) {
            throw new IllegalArgumentException("StatusHistoryItem.actor is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OffsetDateTime at;
        private ReportStateValue fromState;
        private ReportStateValue toState;
        private StatusActor actor;
        private String comment;

        public Builder at(OffsetDateTime value) {
            this.at = value;
            return this;
        }

        public Builder fromState(ReportStateValue value) {
            this.fromState = value;
            return this;
        }

        public Builder toState(ReportStateValue value) {
            this.toState = value;
            return this;
        }

        public Builder actor(StatusActor value) {
            this.actor = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public StatusHistoryItem build() {
            return new StatusHistoryItem(at, fromState, toState, actor, comment);
        }
    }
}
