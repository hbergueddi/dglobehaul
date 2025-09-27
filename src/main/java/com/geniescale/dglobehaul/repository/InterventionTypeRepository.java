package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.InterventionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface InterventionTypeRepository extends JpaRepository<InterventionType, Integer> , JpaSpecificationExecutor<InterventionType> {
}
