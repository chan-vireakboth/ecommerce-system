package mptc.gov.kh.ecommerce.payment.domain.ports.input.message;

import mptc.gov.kh.ecommerce.payment.domain.dto.CreatePaymentCommand;

public interface PaymentRequestMessageListener {

    void completePayment(CreatePaymentCommand createPaymentCommand);

    void cancelPayment(CreatePaymentCommand cancelPaymentCommand);

}
