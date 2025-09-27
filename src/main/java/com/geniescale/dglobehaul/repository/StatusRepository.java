package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface StatusRepository extends JpaRepository<Status, Integer>, JpaSpecificationExecutor<Status> {

    public List<Status> findAllByCategory(Integer category);
}
