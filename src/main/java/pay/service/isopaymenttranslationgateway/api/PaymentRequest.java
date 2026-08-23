package pay.service.isopaymenttranslationgateway.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import pay.service.isopaymenttranslationgateway.domain.Currency;

import java.math.BigDecimal;

/**
 * Client purchase request. Contains business fields only; the gateway
 * assigns identifiers and the ISO 8583 adapter builds the 0200 message.
 */
public record PaymentRequest(
        @NotNull @DecimalMin(value = "0.01", inclusive = true) BigDecimal amount,
        @NotNull Currency currency,
        @NotBlank @Size(max = 8) String terminalId,
        @NotBlank @Size(max = 15) String merchantId
) {
}
