package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.MaintenancePlanDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.BreakdownService;
import com.geniescale.dglobehaul.service.MaintenancePlanService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/maintenance-plans")
public class MaintenancePlanController {
    public final MaintenancePlanService maintenancePlanService;

    public MaintenancePlanController(MaintenancePlanService maintenancePlanService) {
        this.maintenancePlanService = maintenancePlanService;
    }

    @PostMapping
    public ResponseEntity<MaintenancePlanDTO> save(@RequestBody  MaintenancePlanDTO maintenancePlanDTO) {
        MaintenancePlanDTO savedMaintenancePlan = maintenancePlanService.save(maintenancePlanDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMaintenancePlan);
    }


    @PutMapping
    public ResponseEntity<MaintenancePlanDTO> update(@RequestBody  MaintenancePlanDTO maintenancePlanDTO) {
        MaintenancePlanDTO updateMaintenancePlan = maintenancePlanService.update(maintenancePlanDTO);
        return ResponseEntity.ok(updateMaintenancePlan);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deleteMaintenancePlan = maintenancePlanService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deleteMaintenancePlan);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<MaintenancePlanDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<MaintenancePlanDTO> maintenancePlans = maintenancePlanService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(maintenancePlans);
    }

}
