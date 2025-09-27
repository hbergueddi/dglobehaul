package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.ClientContract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ClientContractRepository extends JpaRepository<ClientContract, Integer>, JpaSpecificationExecutor<ClientContract> {
}
