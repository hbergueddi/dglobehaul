package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.TripPricing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TripPricingRepository extends JpaRepository<TripPricing, Integer>, JpaSpecificationExecutor<TripPricing> {
}
