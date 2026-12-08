package mptc.gov.kh.ecommerce.payment.persistence.payment.mapper;

import mptc.gov.kh.ecommerce.payment.domain.entity.Payment;
import mptc.gov.kh.ecommerce.payment.persistence.payment.entity.PaymentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentPersistenceMapper {
    @Mapping(source = "id.value", target = "id")
    @Mapping(source = "customerId.value", target = "customerId")
    @Mapping(source = "orderId.value", target = "orderId")
    @Mapping(source = "price.amount", target = "price")
    @Mapping(source = "paymentStatus", target = "status")
    PaymentEntity paymentToPaymentEntity(Payment payment);

    @Mapping(target = "paymentId.value", source = "id")
    @Mapping(target = "customerId.value", source = "customerId")
    @Mapping(target = "orderId.value", source = "orderId")
    @Mapping(target = "price.amount", source = "price")
    @Mapping(source = "status", target = "paymentStatus")
    Payment paymentEntityToPayment(PaymentEntity paymentEntity);
}
