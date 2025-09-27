package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.TripDocField;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TripDocFieldRepository extends JpaRepository<TripDocField, Integer>, JpaSpecificationExecutor<TripDocField> {
}
