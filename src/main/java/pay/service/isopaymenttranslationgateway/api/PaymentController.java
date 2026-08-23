package pay.service.isopaymenttranslationgateway.api;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pay.service.isopaymenttranslationgateway.application.PaymentService;

@RestController
@RequestMapping("/api/transactions")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public PaymentResponse processTransaction(@Valid @RequestBody PaymentRequest requestBody) {
        return paymentService.processTransaction(requestBody);
    }
}
