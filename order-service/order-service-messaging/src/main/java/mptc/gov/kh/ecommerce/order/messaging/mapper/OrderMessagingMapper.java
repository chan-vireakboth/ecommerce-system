package mptc.gov.kh.ecommerce.order.messaging.mapper;

import mptc.gov.kh.ecommerce.order.domain.dto.CancelOrderPaymentCommand;
import mptc.gov.kh.ecommerce.order.domain.dto.CompleteOrderPaymentCommand;
import mptc.gov.kh.ecommerce.rocketmq.model.PaymentResponseModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMessagingMapper {

    CompleteOrderPaymentCommand paymentResponseModelToCompleteOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );

    CancelOrderPaymentCommand paymentResponseModelToCancelOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );
}
