package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.TripDocumentDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.TripDocumentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/trip-documents")
public class TripDocumentController {
    public final TripDocumentService tripDocumentService;

    public TripDocumentController(TripDocumentService tripDocumentService) {
        this.tripDocumentService = tripDocumentService;
    }

    @PostMapping
    public ResponseEntity<TripDocumentDTO> save(@RequestBody  TripDocumentDTO tripDocumentDTO, MultipartFile file) {
        TripDocumentDTO savedTripDocument = tripDocumentService.save(tripDocumentDTO, file);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTripDocument);
    }


    @PutMapping
    public ResponseEntity<TripDocumentDTO> update(@RequestBody  TripDocumentDTO tripDocumentDTO, MultipartFile file) {
        TripDocumentDTO updatedTripDocument = tripDocumentService.update(tripDocumentDTO,file);
        return ResponseEntity.ok(updatedTripDocument);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedTripDocument = tripDocumentService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedTripDocument);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TripDocumentDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<TripDocumentDTO> tripDocuments = tripDocumentService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(tripDocuments);
    }

    @GetMapping("/all")
    public ResponseEntity<List<TripDocumentDTO>> findAll() {
        return ResponseEntity.ok(tripDocumentService.findAll());
    }

}
