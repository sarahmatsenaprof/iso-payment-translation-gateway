package pay.service.isopaymenttranslationgateway.domain;

/**
 * Business transaction type. ISO 8583 processing code (DE3) is derived from
 * this in the adapter; it is not stored as a wire field on the domain model.
 */
public enum TransactionType {
    PURCHASE
}
