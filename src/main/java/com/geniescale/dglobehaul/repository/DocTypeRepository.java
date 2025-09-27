package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.DocType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface DocTypeRepository extends JpaRepository<DocType, Integer> , JpaSpecificationExecutor<DocType> {

    public List<DocType> findAllByType(Integer type);
}
