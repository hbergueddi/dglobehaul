package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.TripDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.TripService;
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
@RequestMapping("/api/v1/trips")
public class TripController {
    public final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @PostMapping
    public ResponseEntity<TripDTO> save( @RequestBody  TripDTO tripDTO) {
        TripDTO savedTrip = tripService.save(tripDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTrip);
    }


    @PutMapping
    public ResponseEntity<TripDTO> update(@RequestBody  TripDTO tripDTO) {
        TripDTO updatedTrip = tripService.update(tripDTO);
        return ResponseEntity.ok(updatedTrip);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedTrip = tripService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedTrip);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TripDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<TripDTO> trips = tripService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(trips);
    }

    @GetMapping("/all")
    public ResponseEntity<List<TripDTO>> findAll() {
        return ResponseEntity.ok(tripService.findAll());
    }

}
