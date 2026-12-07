package mptc.gov.kh.ecommerce.payment.messaging.mapper;

import mptc.gov.kh.ecommerce.payment.domain.dto.CreatePaymentCommand;
import mptc.gov.kh.ecommerce.rocketmq.model.PaymentRequestModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMessagingMapper {

    CreatePaymentCommand toCreatePaymentCommand(PaymentRequestModel paymentRequestModel);

}
