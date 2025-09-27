package com.geniescale.dglobehaul.repository;


import com.geniescale.dglobehaul.model.TripDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TripDocumentRepository extends JpaRepository<TripDocument, Integer>, JpaSpecificationExecutor<TripDocument> {
}
