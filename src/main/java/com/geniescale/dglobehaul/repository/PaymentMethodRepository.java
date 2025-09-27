package com.geniescale.dglobehaul.repository;

import com.geniescale.dglobehaul.model.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Integer> , JpaSpecificationExecutor<PaymentMethod> {
}
