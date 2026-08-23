package pay.service.isopaymenttranslationgateway.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PaymentTransactionTest {

    @Test
    void representsABusinessPaymentNotAWireMessage() {
        PaymentTransaction transaction = new PaymentTransaction(
                "txn-1",
                TransactionType.PURCHASE,
                new BigDecimal("10.50"),
                Currency.ZAR,
                "000001",
                "TERM0001",
                "MERCH0000000001",
                TransactionStatus.RECEIVED
        );

        assertEquals("txn-1", transaction.transactionId());
        assertEquals(TransactionType.PURCHASE, transaction.transactionType());
        assertEquals(new BigDecimal("10.50"), transaction.amount());
        assertEquals(Currency.ZAR, transaction.currency());
        assertEquals("000001", transaction.stan());
        assertEquals("TERM0001", transaction.terminalId());
        assertEquals("MERCH0000000001", transaction.merchantId());
        assertEquals(TransactionStatus.RECEIVED, transaction.status());
    }

    @Test
    void withStatusReturnsACopyWithTheNewBusinessStatus() {
        PaymentTransaction original = new PaymentTransaction(
                "txn-1",
                TransactionType.PURCHASE,
                new BigDecimal("10.50"),
                Currency.ZAR,
                "000001",
                "TERM0001",
                "MERCH0000000001",
                TransactionStatus.RECEIVED
        );

        PaymentTransaction approved = original.withStatus(TransactionStatus.APPROVED);

        assertEquals(TransactionStatus.APPROVED, approved.status());
        assertEquals(original.transactionId(), approved.transactionId());
        assertEquals(TransactionStatus.RECEIVED, original.status());
    }

    @Test
    void rejectsMissingBusinessFields() {
        assertThrows(NullPointerException.class, () -> new PaymentTransaction(
                null,
                TransactionType.PURCHASE,
                new BigDecimal("10.50"),
                Currency.ZAR,
                "000001",
                "TERM0001",
                "MERCH0000000001",
                TransactionStatus.RECEIVED
        ));
    }
}
