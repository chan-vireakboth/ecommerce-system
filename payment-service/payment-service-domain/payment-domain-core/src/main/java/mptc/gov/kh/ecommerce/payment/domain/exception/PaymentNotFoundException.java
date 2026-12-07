package mptc.gov.kh.ecommerce.payment.domain.exception;

import mptc.gov.kh.ecommerce.domain.exception.DomainException;

public class PaymentNotFoundException extends DomainException {

    public PaymentNotFoundException(String message) {
        super(message);
    }

    public PaymentNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
