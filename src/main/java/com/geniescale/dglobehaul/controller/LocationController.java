package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.LocationDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.LocationService;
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
@RequestMapping("/api/v1/locations")
public class LocationController {
    public final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping
    public ResponseEntity<LocationDTO> save( @RequestBody  LocationDTO locationDTO) {
        LocationDTO savedLocation = locationService.save(locationDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLocation);
    }


    @PutMapping
    public ResponseEntity<LocationDTO> update(@RequestBody  LocationDTO locationDTO) {
        LocationDTO updatedLocation = locationService.update(locationDTO);
        return ResponseEntity.ok(updatedLocation);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedLocation = locationService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedLocation);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<LocationDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<LocationDTO> locations = locationService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(locations);
    }

    @GetMapping("/all")
    public ResponseEntity<List<LocationDTO>> findAll() {
        return ResponseEntity.ok(locationService.findAll());
    }

}
