package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.InterventionTypeDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.InterventionTypeService;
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
@RequestMapping("/api/v1/intervention-types")
public class InterventionTypeController {
    public final InterventionTypeService interventionTypeService;

    public InterventionTypeController(InterventionTypeService interventionTypeService) {
        this.interventionTypeService = interventionTypeService;
    }

    @PostMapping
    public ResponseEntity<InterventionTypeDTO> save( @RequestBody  InterventionTypeDTO interventionTypeDTO) {
        InterventionTypeDTO savedInterventionType = interventionTypeService.save(interventionTypeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedInterventionType);
    }


    @PutMapping
    public ResponseEntity<InterventionTypeDTO> update(@RequestBody  InterventionTypeDTO interventionTypeDTO) {
        InterventionTypeDTO updatedInterventionType = interventionTypeService.update(interventionTypeDTO);
        return ResponseEntity.ok(updatedInterventionType);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedInterventionType = interventionTypeService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedInterventionType);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<InterventionTypeDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<InterventionTypeDTO> interventionTypes = interventionTypeService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(interventionTypes);
    }

    @GetMapping("/all")
    public ResponseEntity<List<InterventionTypeDTO>> findAll() {
        return ResponseEntity.ok(interventionTypeService.findAll());
    }

}
