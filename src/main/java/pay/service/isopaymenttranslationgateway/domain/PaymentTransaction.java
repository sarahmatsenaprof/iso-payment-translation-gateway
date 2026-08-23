package pay.service.isopaymenttranslationgateway.domain;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Canonical business payment, independent of any wire protocol.
 * <p>
 * ISO 8583 details such as MTI, bitmap, PAN (DE2), and DE39 response codes
 * belong in the protocol adapter, not in this model. That keeps a future
 * ISO 20022 mapping from depending on ISO 8583 field packing.
 */
public record PaymentTransaction(
        String transactionId,
        TransactionType transactionType,
        BigDecimal amount,
        Currency currency,
        String stan,
        String terminalId,
        String merchantId,
        TransactionStatus status
) {
    public PaymentTransaction {
        Objects.requireNonNull(transactionId, "transactionId");
        Objects.requireNonNull(transactionType, "transactionType");
        Objects.requireNonNull(amount, "amount");
        Objects.requireNonNull(currency, "currency");
        Objects.requireNonNull(stan, "stan");
        Objects.requireNonNull(terminalId, "terminalId");
        Objects.requireNonNull(merchantId, "merchantId");
        Objects.requireNonNull(status, "status");
    }

    public PaymentTransaction withStatus(TransactionStatus newStatus) {
        return new PaymentTransaction(
                transactionId,
                transactionType,
                amount,
                currency,
                stan,
                terminalId,
                merchantId,
                newStatus
        );
    }
}
