package mptc.gov.kh.ecommerce.payment.domain;

import mptc.gov.kh.ecommerce.payment.domain.entity.CreditEntry;
import mptc.gov.kh.ecommerce.payment.domain.entity.CreditHistory;
import mptc.gov.kh.ecommerce.payment.domain.entity.Payment;
import mptc.gov.kh.ecommerce.payment.domain.event.PaymentEvent;

import java.util.List;

public interface PaymentDomainService {

    PaymentEvent validateAndInitiatePayment(Payment payment,
                                            CreditEntry creditEntry,
                                            List<CreditHistory> creditHistories,
                                            List<String> failureMessages);

    PaymentEvent validateAndCancelPayment(Payment payment,
                                          CreditEntry creditEntry,
                                          List<CreditHistory> creditHistories,
                                          List<String> failureMessages);
}
