package pay.service.isopaymenttranslationgateway.application;

import org.junit.jupiter.api.Test;
import pay.service.isopaymenttranslationgateway.api.PaymentRequest;
import pay.service.isopaymenttranslationgateway.api.PaymentResponse;
import pay.service.isopaymenttranslationgateway.domain.Currency;
import pay.service.isopaymenttranslationgateway.domain.TransactionStatus;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PaymentServiceImplTest {

    private final PaymentServiceImpl paymentService = new PaymentServiceImpl();

    @Test
    void processTransactionMapsBusinessFieldsAndAssignsIdentifiers() {
        PaymentRequest request = new PaymentRequest(
                new BigDecimal("10.50"),
                Currency.ZAR,
                "TERM0001",
                "MERCH0000000001"
        );

        PaymentResponse response = paymentService.processTransaction(request);

        assertNotNull(response.transactionId());
        assertFalse(response.transactionId().isBlank());
        assertEquals("000001", response.stan());
        assertEquals(new BigDecimal("10.50"), response.amount());
        assertEquals(Currency.ZAR, response.currency());
        assertEquals(TransactionStatus.RECEIVED, response.status());
    }

    @Test
    void processTransactionIncrementsStan() {
        PaymentRequest request = new PaymentRequest(
                new BigDecimal("10.50"),
                Currency.ZAR,
                "TERM0001",
                "MERCH0000000001"
        );

        PaymentResponse first = paymentService.processTransaction(request);
        PaymentResponse second = paymentService.processTransaction(request);

        assertEquals("000001", first.stan());
        assertEquals("000002", second.stan());
    }
}
