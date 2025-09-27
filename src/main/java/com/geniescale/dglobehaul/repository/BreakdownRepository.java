package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.Breakdown;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface BreakdownRepository extends JpaRepository<Breakdown, Integer>, JpaSpecificationExecutor<Breakdown> {
}
