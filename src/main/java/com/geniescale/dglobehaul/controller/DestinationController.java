package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.DestinationDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.DestinationService;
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
@RequestMapping("/api/v1/destinations")
public class DestinationController {
    public final DestinationService destinationService;

    public DestinationController(DestinationService destinationService) {
        this.destinationService = destinationService;
    }

    @PostMapping
    public ResponseEntity<DestinationDTO> save( @RequestBody  DestinationDTO destinationDTO) {
        DestinationDTO savedDestination = destinationService.save(destinationDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDestination);
    }


    @PutMapping
    public ResponseEntity<DestinationDTO> update(@RequestBody  DestinationDTO destinationDTO) {
        DestinationDTO updatedDestination = destinationService.update(destinationDTO);
        return ResponseEntity.ok(updatedDestination);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedDestination = destinationService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedDestination);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<DestinationDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<DestinationDTO> destinations = destinationService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(destinations);
    }

    @GetMapping("/all")
    public ResponseEntity<List<DestinationDTO>> findAll() {
        return ResponseEntity.ok(destinationService.findAll());
    }

}
