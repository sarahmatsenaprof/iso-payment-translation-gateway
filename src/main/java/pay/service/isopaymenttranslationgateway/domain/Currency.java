package pay.service.isopaymenttranslationgateway.domain;

/**
 * ISO 4217 currency. The alphabetic code is the business identifier;
 * {@link #numericCode()} is what ISO 8583 DE49 uses on the wire.
 */
public enum Currency {
    ZAR("ZAR", "710");

    private final String alphabeticCode;
    private final String numericCode;

    Currency(String alphabeticCode, String numericCode) {
        this.alphabeticCode = alphabeticCode;
        this.numericCode = numericCode;
    }

    public String alphabeticCode() {
        return alphabeticCode;
    }

    public String numericCode() {
        return numericCode;
    }
}
