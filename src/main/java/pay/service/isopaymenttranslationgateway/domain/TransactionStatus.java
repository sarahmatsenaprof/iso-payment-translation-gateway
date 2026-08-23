package pay.service.isopaymenttranslationgateway.domain;

/**
 * Business outcome of a payment, not an ISO 8583 DE39 value.
 * Protocol adapters map DE39 (00, 05, 51, 91, ...) onto these statuses.
 */
public enum TransactionStatus {
    RECEIVED,
    APPROVED,
    DECLINED,
    UNAVAILABLE
}
