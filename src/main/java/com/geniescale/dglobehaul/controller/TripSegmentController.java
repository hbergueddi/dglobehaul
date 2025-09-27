package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.dto.TripSegmentDTO;
import com.geniescale.dglobehaul.service.TripSegmentService;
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
@RequestMapping("/api/v1/trip-segments")
public class TripSegmentController {
    public final TripSegmentService tripSegmentService;

    public TripSegmentController(TripSegmentService tripSegmentService) {
        this.tripSegmentService = tripSegmentService;
    }

    @PostMapping
    public ResponseEntity<TripSegmentDTO> save( @RequestBody  TripSegmentDTO tripSegmentDTO) {
        TripSegmentDTO savedTripSegment = tripSegmentService.save(tripSegmentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTripSegment);
    }


    @PutMapping
    public ResponseEntity<TripSegmentDTO> update(@RequestBody  TripSegmentDTO tripSegmentDTO) {
        TripSegmentDTO updatedTripSegment = tripSegmentService.update(tripSegmentDTO);
        return ResponseEntity.ok(updatedTripSegment);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedTripSegment = tripSegmentService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedTripSegment);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TripSegmentDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<TripSegmentDTO> tripSegments = tripSegmentService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(tripSegments);
    }

    @GetMapping("/all")
    public ResponseEntity<List<TripSegmentDTO>> findAll() {
        return ResponseEntity.ok(tripSegmentService.findAll());
    }

}
