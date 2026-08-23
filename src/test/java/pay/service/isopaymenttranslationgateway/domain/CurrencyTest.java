package pay.service.isopaymenttranslationgateway.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CurrencyTest {

    @Test
    void zarCarriesIso4217AlphabeticAndNumericCodes() {
        assertEquals("ZAR", Currency.ZAR.alphabeticCode());
        assertEquals("710", Currency.ZAR.numericCode());
    }
}
