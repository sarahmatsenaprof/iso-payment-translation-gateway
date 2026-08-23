package pay.service.isopaymenttranslationgateway.api;

import pay.service.isopaymenttranslationgateway.domain.Currency;
import pay.service.isopaymenttranslationgateway.domain.PaymentTransaction;
import pay.service.isopaymenttranslationgateway.domain.TransactionStatus;

import java.math.BigDecimal;

public record PaymentResponse(
        String transactionId,
        TransactionStatus status,
        String stan,
        BigDecimal amount,
        Currency currency
) {
    public static PaymentResponse from(PaymentTransaction transaction) {
        return new PaymentResponse(
                transaction.transactionId(),
                transaction.status(),
                transaction.stan(),
                transaction.amount(),
                transaction.currency()
        );
    }
}
