package mptc.gov.kh.ecommerce.payment.domain.usecase;

import mptc.gov.kh.ecommerce.payment.domain.dto.CreatePaymentCommand;
import mptc.gov.kh.ecommerce.payment.domain.ports.input.message.PaymentRequestMessageListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentUseCase implements PaymentRequestMessageListener {
    @Override
    public void completePayment(CreatePaymentCommand createPaymentCommand) {
        log.info("Start completePayment use case with orderId: {}", createPaymentCommand.orderId());
    }

    @Override
    public void cancelPayment(CreatePaymentCommand cancelPaymentCommand) {
        log.info("Start cancelPayment use case with orderId: {}", cancelPaymentCommand.orderId());
    }
}
