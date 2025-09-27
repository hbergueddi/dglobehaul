package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.RouteType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RouteTypeRepository extends JpaRepository<RouteType, Integer>, JpaSpecificationExecutor<RouteType> {
}
