package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.MaintenanceInterventionDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.MaintenanceInterventionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/maintenance-interventions")
public class MaintenanceInterventionController {
    public final MaintenanceInterventionService maintenanceInterventionService;

    public MaintenanceInterventionController(MaintenanceInterventionService maintenanceInterventionService) {
        this.maintenanceInterventionService = maintenanceInterventionService;
    }

    @PostMapping
    public ResponseEntity<MaintenanceInterventionDTO> save(@RequestBody  MaintenanceInterventionDTO maintenanceInterventionDTO) {
        MaintenanceInterventionDTO savedMaintenanceIntervention = maintenanceInterventionService.save(maintenanceInterventionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMaintenanceIntervention);
    }


    @PutMapping
    public ResponseEntity<MaintenanceInterventionDTO> update(@RequestBody  MaintenanceInterventionDTO maintenanceInterventionDTO) {
        MaintenanceInterventionDTO updateMaintenanceIntervention = maintenanceInterventionService.update(maintenanceInterventionDTO);
        return ResponseEntity.ok(updateMaintenanceIntervention);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deleteMaintenanceIntervention = maintenanceInterventionService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deleteMaintenanceIntervention);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<MaintenanceInterventionDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<MaintenanceInterventionDTO> maintenanceInterventions = maintenanceInterventionService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(maintenanceInterventions);
    }

}
