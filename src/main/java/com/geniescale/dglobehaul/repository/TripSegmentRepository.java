package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.TripSegment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TripSegmentRepository extends JpaRepository<TripSegment, Integer>, JpaSpecificationExecutor<TripSegment> {
}
