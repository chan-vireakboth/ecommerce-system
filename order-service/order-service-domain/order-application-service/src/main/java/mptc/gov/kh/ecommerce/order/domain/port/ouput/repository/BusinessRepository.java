package mptc.gov.kh.ecommerce.order.domain.port.ouput.repository;

import mptc.gov.kh.ecommerce.order.domain.entity.Business;

import java.util.Optional;

public interface BusinessRepository {

    Optional<Business> findBusiness(Business business);

}
