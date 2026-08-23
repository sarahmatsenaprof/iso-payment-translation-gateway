package pay.service.isopaymenttranslationgateway.application;

import pay.service.isopaymenttranslationgateway.api.PaymentRequest;
import pay.service.isopaymenttranslationgateway.api.PaymentResponse;

public interface PaymentService {

    PaymentResponse processTransaction(PaymentRequest paymentRequest);
}
