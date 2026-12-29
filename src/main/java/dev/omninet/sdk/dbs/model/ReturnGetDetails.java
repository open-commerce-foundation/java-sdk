package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnGetDetails {

    @JsonProperty("return_id")
    private final String returnId;
    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("status")
    private final ReturnStatus status;
    @JsonProperty("customer")
    private final ReturnListCustomer customer;
    @JsonProperty("recipient")
    private final ReturnListRecipient recipient;
    @JsonProperty("product_name")
    private final String productName;
    @JsonProperty("reason")
    private final ReturnReasonInfo reason;
    @JsonProperty("delivery")
    private final ReturnDelivery delivery;
    @JsonProperty("delivery_date")
    private final OrderDeliveryDate deliveryDate;
    @JsonProperty("return_request_reviewed_at")
    private final OffsetDateTime returnRequestReviewedAt;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("merchant_comment")
    private final ReturnMerchantComment merchantComment;
    @JsonProperty("status_history")
    private final List<ReturnStatusHistory> statusHistory;
    @JsonProperty("client_attachments")
    private final List<String> clientAttachments;
    @JsonProperty("merchant_attachments")
    private final List<ReturnMerchantAttachment> merchantAttachments;
    @JsonProperty("money")
    private final ReturnMoneyBreakdown money;
    @JsonProperty("exemplar")
    private final ReturnExemplar exemplar;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnGetDetails(@JsonProperty("return_id") String returnId,
            @JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("location_id") String locationId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("status") ReturnStatus status,
            @JsonProperty("customer") ReturnListCustomer customer,
            @JsonProperty("recipient") ReturnListRecipient recipient,
            @JsonProperty("product_name") String productName,
            @JsonProperty("reason") ReturnReasonInfo reason,
            @JsonProperty("delivery") ReturnDelivery delivery,
            @JsonProperty("delivery_date") OrderDeliveryDate deliveryDate,
            @JsonProperty("return_request_reviewed_at") OffsetDateTime returnRequestReviewedAt,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("merchant_comment") ReturnMerchantComment merchantComment,
            @JsonProperty("status_history") List<ReturnStatusHistory> statusHistory,
            @JsonProperty("client_attachments") List<String> clientAttachments,
            @JsonProperty("merchant_attachments") List<ReturnMerchantAttachment> merchantAttachments,
            @JsonProperty("money") ReturnMoneyBreakdown money,
            @JsonProperty("exemplar") ReturnExemplar exemplar) {
        this.returnId = returnId;
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.locationId = locationId;
        this.productId = productId;
        this.offerId = offerId;
        this.status = status;
        this.customer = customer;
        this.recipient = recipient;
        this.productName = productName;
        this.reason = reason;
        this.delivery = delivery;
        this.deliveryDate = deliveryDate;
        this.returnRequestReviewedAt = returnRequestReviewedAt;
        this.createdAt = createdAt;
        this.merchantComment = merchantComment;
        this.statusHistory = statusHistory;
        this.clientAttachments = clientAttachments;
        this.merchantAttachments = merchantAttachments;
        this.money = money;
        this.exemplar = exemplar;
    }

    public String returnId() {
        return this.returnId;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String locationId() {
        return this.locationId;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public ReturnStatus status() {
        return this.status;
    }

    public ReturnListCustomer customer() {
        return this.customer;
    }

    public ReturnListRecipient recipient() {
        return this.recipient;
    }

    public String productName() {
        return this.productName;
    }

    public ReturnReasonInfo reason() {
        return this.reason;
    }

    public ReturnDelivery delivery() {
        return this.delivery;
    }

    public OrderDeliveryDate deliveryDate() {
        return this.deliveryDate;
    }

    public OffsetDateTime returnRequestReviewedAt() {
        return this.returnRequestReviewedAt;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public ReturnMerchantComment merchantComment() {
        return this.merchantComment;
    }

    public List<ReturnStatusHistory> statusHistory() {
        return this.statusHistory;
    }

    public List<String> clientAttachments() {
        return this.clientAttachments;
    }

    public List<ReturnMerchantAttachment> merchantAttachments() {
        return this.merchantAttachments;
    }

    public ReturnMoneyBreakdown money() {
        return this.money;
    }

    public ReturnExemplar exemplar() {
        return this.exemplar;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnGetDetails)) {
            return false;
        }
        ReturnGetDetails other = (ReturnGetDetails) obj;
        return java.util.Objects.equals(this.returnId, other.returnId)
                && java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.customer, other.customer)
                && java.util.Objects.equals(this.recipient, other.recipient)
                && java.util.Objects.equals(this.productName, other.productName)
                && java.util.Objects.equals(this.reason, other.reason)
                && java.util.Objects.equals(this.delivery, other.delivery)
                && java.util.Objects.equals(this.deliveryDate, other.deliveryDate)
                && java.util.Objects.equals(this.returnRequestReviewedAt, other.returnRequestReviewedAt)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.merchantComment, other.merchantComment)
                && java.util.Objects.equals(this.statusHistory, other.statusHistory)
                && java.util.Objects.equals(this.clientAttachments, other.clientAttachments)
                && java.util.Objects.equals(this.merchantAttachments, other.merchantAttachments)
                && java.util.Objects.equals(this.money, other.money)
                && java.util.Objects.equals(this.exemplar, other.exemplar);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returnId, this.merchantOrderId, this.clientOrderId,
                this.locationId, this.productId, this.offerId, this.status, this.customer, this.recipient,
                this.productName, this.reason, this.delivery, this.deliveryDate, this.returnRequestReviewedAt,
                this.createdAt, this.merchantComment, this.statusHistory, this.clientAttachments,
                this.merchantAttachments, this.money, this.exemplar);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnGetDetails[")
                .append("returnId=").append(this.returnId)
                .append(", merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", locationId=").append(this.locationId)
                .append(", productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", status=").append(this.status)
                .append(", customer=").append(this.customer)
                .append(", recipient=").append(this.recipient)
                .append(", productName=").append(this.productName)
                .append(", reason=").append(this.reason)
                .append(", delivery=").append(this.delivery)
                .append(", deliveryDate=").append(this.deliveryDate)
                .append(", returnRequestReviewedAt=").append(this.returnRequestReviewedAt)
                .append(", createdAt=").append(this.createdAt)
                .append(", merchantComment=").append(this.merchantComment)
                .append(", statusHistory=").append(this.statusHistory)
                .append(", clientAttachments=").append(this.clientAttachments)
                .append(", merchantAttachments=").append(this.merchantAttachments)
                .append(", money=").append(this.money)
                .append(", exemplar=").append(this.exemplar)
                .append(']').toString();
    }

    public void validate() {
        if (returnId == null) {
            throw new IllegalArgumentException("ReturnGetDetails.returnId is required");
        }

        if (merchantOrderId == null) {
            throw new IllegalArgumentException("ReturnGetDetails.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("ReturnGetDetails.clientOrderId is required");
        }

        if (locationId == null) {
            throw new IllegalArgumentException("ReturnGetDetails.locationId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("ReturnGetDetails.status is required");
        }

        if (customer != null) {
            customer.validate();
        }

        if (recipient != null) {
            recipient.validate();
        }

        if (productName == null) {
            throw new IllegalArgumentException("ReturnGetDetails.productName is required");
        }

        if (reason == null) {
            throw new IllegalArgumentException("ReturnGetDetails.reason is required");
        }
        if (reason != null) {
            reason.validate();
        }

        if (delivery == null) {
            throw new IllegalArgumentException("ReturnGetDetails.delivery is required");
        }
        if (delivery != null) {
            delivery.validate();
        }

        if (deliveryDate != null) {
            deliveryDate.validate();
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("ReturnGetDetails.createdAt is required");
        }

        if (merchantComment != null) {
            merchantComment.validate();
        }

        if (statusHistory == null) {
            throw new IllegalArgumentException("ReturnGetDetails.statusHistory is required");
        }
        if (statusHistory != null) {
            for (var item2 : statusHistory) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (merchantAttachments != null) {
            for (var item2 : merchantAttachments) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (money == null) {
            throw new IllegalArgumentException("ReturnGetDetails.money is required");
        }
        if (money != null) {
            money.validate();
        }

        if (exemplar != null) {
            exemplar.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String returnId;
        private String merchantOrderId;
        private String clientOrderId;
        private String locationId;
        private String productId;
        private String offerId;
        private ReturnStatus status;
        private ReturnListCustomer customer;
        private ReturnListRecipient recipient;
        private String productName;
        private ReturnReasonInfo reason;
        private ReturnDelivery delivery;
        private OrderDeliveryDate deliveryDate;
        private OffsetDateTime returnRequestReviewedAt;
        private OffsetDateTime createdAt;
        private ReturnMerchantComment merchantComment;
        private List<ReturnStatusHistory> statusHistory;
        private List<String> clientAttachments;
        private List<ReturnMerchantAttachment> merchantAttachments;
        private ReturnMoneyBreakdown money;
        private ReturnExemplar exemplar;

        public Builder returnId(String value) {
            this.returnId = value;
            return this;
        }

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder status(ReturnStatus value) {
            this.status = value;
            return this;
        }

        public Builder customer(ReturnListCustomer value) {
            this.customer = value;
            return this;
        }

        public Builder recipient(ReturnListRecipient value) {
            this.recipient = value;
            return this;
        }

        public Builder productName(String value) {
            this.productName = value;
            return this;
        }

        public Builder reason(ReturnReasonInfo value) {
            this.reason = value;
            return this;
        }

        public Builder delivery(ReturnDelivery value) {
            this.delivery = value;
            return this;
        }

        public Builder deliveryDate(OrderDeliveryDate value) {
            this.deliveryDate = value;
            return this;
        }

        public Builder returnRequestReviewedAt(OffsetDateTime value) {
            this.returnRequestReviewedAt = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public Builder merchantComment(ReturnMerchantComment value) {
            this.merchantComment = value;
            return this;
        }

        public Builder statusHistory(List<ReturnStatusHistory> value) {
            this.statusHistory = value;
            return this;
        }

        public Builder clientAttachments(List<String> value) {
            this.clientAttachments = value;
            return this;
        }

        public Builder merchantAttachments(List<ReturnMerchantAttachment> value) {
            this.merchantAttachments = value;
            return this;
        }

        public Builder money(ReturnMoneyBreakdown value) {
            this.money = value;
            return this;
        }

        public Builder exemplar(ReturnExemplar value) {
            this.exemplar = value;
            return this;
        }

        public ReturnGetDetails build() {
            return new ReturnGetDetails(returnId, merchantOrderId, clientOrderId, locationId, productId,
                    offerId, status, customer, recipient, productName, reason, delivery, deliveryDate,
                    returnRequestReviewedAt, createdAt, merchantComment, statusHistory, clientAttachments,
                    merchantAttachments, money, exemplar);
        }
    }
}
