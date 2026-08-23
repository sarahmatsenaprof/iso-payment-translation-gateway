package pay.service.isopaymenttranslationgateway.application;

import org.springframework.stereotype.Service;
import pay.service.isopaymenttranslationgateway.api.PaymentRequest;
import pay.service.isopaymenttranslationgateway.api.PaymentResponse;
import pay.service.isopaymenttranslationgateway.domain.PaymentTransaction;
import pay.service.isopaymenttranslationgateway.domain.TransactionStatus;
import pay.service.isopaymenttranslationgateway.domain.TransactionType;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class PaymentServiceImpl implements PaymentService {

    private static final int STAN_MAX = 999_999;

    private final AtomicInteger stanSequence = new AtomicInteger(0);

    @Override
    public PaymentResponse processTransaction(PaymentRequest paymentRequest) {
        PaymentTransaction transaction = new PaymentTransaction(
                UUID.randomUUID().toString(),
                TransactionType.PURCHASE,
                paymentRequest.amount(),
                paymentRequest.currency(),
                nextStan(),
                paymentRequest.terminalId(),
                paymentRequest.merchantId(),
                TransactionStatus.RECEIVED
        );
        return PaymentResponse.from(transaction);
    }

    private String nextStan() {
        int value = stanSequence.incrementAndGet();
        if (value > STAN_MAX) {
            stanSequence.set(1);
            value = 1;
        }
        return String.format("%06d", value);
    }
}
