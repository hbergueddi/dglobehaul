package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.DriverDoc;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DriverDocRepository extends JpaRepository<DriverDoc, Integer> {
     List<DriverDoc> findAllByDriverId(Integer driverId);
}
