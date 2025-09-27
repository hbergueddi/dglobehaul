package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.TripDocFieldDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.TripDocFieldService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/trip-doc-fields")
public class TripDocFieldController {
    public final TripDocFieldService tripDocFieldService;

    public TripDocFieldController(TripDocFieldService tripDocFieldService) {
        this.tripDocFieldService = tripDocFieldService;
    }

    @PostMapping
    public ResponseEntity<TripDocFieldDTO> save( @RequestBody  TripDocFieldDTO tripDocFieldDTO) {
        TripDocFieldDTO savedTripDocField = tripDocFieldService.save(tripDocFieldDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTripDocField);
    }


    @PutMapping
    public ResponseEntity<TripDocFieldDTO> update(@RequestBody  TripDocFieldDTO tripDocFieldDTO) {
        TripDocFieldDTO updatedTripDocField = tripDocFieldService.update(tripDocFieldDTO);
        return ResponseEntity.ok(updatedTripDocField);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedTripDocField = tripDocFieldService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedTripDocField);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TripDocFieldDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<TripDocFieldDTO> tripDocFields = tripDocFieldService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(tripDocFields);
    }

    @GetMapping("/all")
    public ResponseEntity<List<TripDocFieldDTO>> findAll() {
        return ResponseEntity.ok(tripDocFieldService.findAll());
    }

}
