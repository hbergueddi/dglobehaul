package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.FuelConsumptionDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.FuelConsumptionService;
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
@RequestMapping("/api/v1/fuel-consumptions")
public class FuelConsumptionController {
    public final FuelConsumptionService fuelConsumptionService;

    public FuelConsumptionController(FuelConsumptionService fuelConsumptionService) {
        this.fuelConsumptionService = fuelConsumptionService;
    }

    @PostMapping
    public ResponseEntity<FuelConsumptionDTO> save( @RequestBody  FuelConsumptionDTO fuelConsumptionDTO, MultipartFile file) {
        FuelConsumptionDTO savedFuelConsumption = fuelConsumptionService.save(fuelConsumptionDTO, file);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFuelConsumption);
    }


    @PutMapping
    public ResponseEntity<FuelConsumptionDTO> update(@RequestBody  FuelConsumptionDTO fuelConsumptionDTO, MultipartFile file) {
        FuelConsumptionDTO updatedFuelConsumption = fuelConsumptionService.update(fuelConsumptionDTO,file);
        return ResponseEntity.ok(updatedFuelConsumption);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedFuelConsumption = fuelConsumptionService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedFuelConsumption);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<FuelConsumptionDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<FuelConsumptionDTO> fuelConsumptions = fuelConsumptionService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(fuelConsumptions);
    }

    @GetMapping("/all")
    public ResponseEntity<List<FuelConsumptionDTO>> findAll() {
        return ResponseEntity.ok(fuelConsumptionService.findAll());
    }

}
