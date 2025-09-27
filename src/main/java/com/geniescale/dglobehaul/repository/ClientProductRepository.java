package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.ClientProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface ClientProductRepository extends JpaRepository<ClientProduct, Integer>, JpaSpecificationExecutor<ClientProduct> {

    public List<ClientProduct> findAllByClientId(Integer clientId);
}
