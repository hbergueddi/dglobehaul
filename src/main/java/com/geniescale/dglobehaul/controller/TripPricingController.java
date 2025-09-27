package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.TripPricingDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.TripPricingService;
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
@RequestMapping("/api/v1/trip-pricing")
public class TripPricingController {
    public final TripPricingService tripPricingService;

    public TripPricingController(TripPricingService tripPricingService) {
        this.tripPricingService = tripPricingService;
    }

    @PostMapping
    public ResponseEntity<TripPricingDTO> save( @RequestBody  TripPricingDTO tripPricingDTO) {
        TripPricingDTO savedTripPricing = tripPricingService.save(tripPricingDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTripPricing);
    }


    @PutMapping
    public ResponseEntity<TripPricingDTO> update(@RequestBody  TripPricingDTO tripPricingDTO) {
        TripPricingDTO updatedTripPricing = tripPricingService.update(tripPricingDTO);
        return ResponseEntity.ok(updatedTripPricing);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedTripPricing = tripPricingService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedTripPricing);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TripPricingDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<TripPricingDTO> tripPricings = tripPricingService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(tripPricings);
    }

    @GetMapping("/all")
    public ResponseEntity<List<TripPricingDTO>> findAll() {
        return ResponseEntity.ok(tripPricingService.findAll());
    }

}
