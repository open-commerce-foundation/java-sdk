package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboUpd {

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "is_required")
    private final Boolean isRequired;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "send_stage")
    private final ShipmentFboUpdSendStage sendStage;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "edo_status")
    private final ShipmentFboUpdEdoStatus edoStatus;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "edo_status_reason")
    private final String edoStatusReason;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "edo_status_changed_at")
    private final OffsetDateTime edoStatusChangedAt;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "number")
    private final String number;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "date")
    private final String date;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "replaced_document_id")
    private final String replacedDocumentId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboUpd(@JsonProperty("is_required") Boolean isRequired,
            @JsonProperty("send_stage") ShipmentFboUpdSendStage sendStage,
            @JsonProperty("edo_status") ShipmentFboUpdEdoStatus edoStatus,
            @JsonProperty("edo_status_reason") String edoStatusReason,
            @JsonProperty("edo_status_changed_at") OffsetDateTime edoStatusChangedAt,
            @JsonProperty("number") String number,
            @JsonProperty("date") String date,
            @JsonProperty("replaced_document_id") String replacedDocumentId) {
        this.isRequired = isRequired;
        this.sendStage = sendStage;
        this.edoStatus = edoStatus;
        this.edoStatusReason = edoStatusReason;
        this.edoStatusChangedAt = edoStatusChangedAt;
        this.number = number;
        this.date = date;
        this.replacedDocumentId = replacedDocumentId;
    }

    public Boolean isRequired() {
        return this.isRequired;
    }

    public ShipmentFboUpdSendStage sendStage() {
        return this.sendStage;
    }

    public ShipmentFboUpdEdoStatus edoStatus() {
        return this.edoStatus;
    }

    public String edoStatusReason() {
        return this.edoStatusReason;
    }

    public OffsetDateTime edoStatusChangedAt() {
        return this.edoStatusChangedAt;
    }

    public String number() {
        return this.number;
    }

    public String date() {
        return this.date;
    }

    public String replacedDocumentId() {
        return this.replacedDocumentId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboUpd)) {
            return false;
        }
        ShipmentFboUpd other = (ShipmentFboUpd) obj;
        return java.util.Objects.equals(this.isRequired, other.isRequired)
                && java.util.Objects.equals(this.sendStage, other.sendStage)
                && java.util.Objects.equals(this.edoStatus, other.edoStatus)
                && java.util.Objects.equals(this.edoStatusReason, other.edoStatusReason)
                && java.util.Objects.equals(this.edoStatusChangedAt, other.edoStatusChangedAt)
                && java.util.Objects.equals(this.number, other.number)
                && java.util.Objects.equals(this.date, other.date)
                && java.util.Objects.equals(this.replacedDocumentId, other.replacedDocumentId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.isRequired, this.sendStage, this.edoStatus, this.edoStatusReason,
                this.edoStatusChangedAt, this.number, this.date, this.replacedDocumentId);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboUpd[")
                .append("isRequired=").append(this.isRequired)
                .append(", sendStage=").append(this.sendStage)
                .append(", edoStatus=").append(this.edoStatus)
                .append(", edoStatusReason=").append(this.edoStatusReason)
                .append(", edoStatusChangedAt=").append(this.edoStatusChangedAt)
                .append(", number=").append(this.number)
                .append(", date=").append(this.date)
                .append(", replacedDocumentId=").append(this.replacedDocumentId)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean isRequired;
        private ShipmentFboUpdSendStage sendStage;
        private ShipmentFboUpdEdoStatus edoStatus;
        private String edoStatusReason;
        private OffsetDateTime edoStatusChangedAt;
        private String number;
        private String date;
        private String replacedDocumentId;

        public Builder isRequired(Boolean value) {
            this.isRequired = value;
            return this;
        }

        public Builder sendStage(ShipmentFboUpdSendStage value) {
            this.sendStage = value;
            return this;
        }

        public Builder edoStatus(ShipmentFboUpdEdoStatus value) {
            this.edoStatus = value;
            return this;
        }

        public Builder edoStatusReason(String value) {
            this.edoStatusReason = value;
            return this;
        }

        public Builder edoStatusChangedAt(OffsetDateTime value) {
            this.edoStatusChangedAt = value;
            return this;
        }

        public Builder number(String value) {
            this.number = value;
            return this;
        }

        public Builder date(String value) {
            this.date = value;
            return this;
        }

        public Builder replacedDocumentId(String value) {
            this.replacedDocumentId = value;
            return this;
        }

        public ShipmentFboUpd build() {
            return new ShipmentFboUpd(isRequired, sendStage, edoStatus, edoStatusReason, edoStatusChangedAt,
                    number, date, replacedDocumentId);
        }
    }
}
