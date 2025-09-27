package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.FuelStationDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.FuelStationService;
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
@RequestMapping("/api/v1/fuel-stations")
public class FuelStationController {
    public final FuelStationService fuelStationService;

    public FuelStationController(FuelStationService fuelStationService) {
        this.fuelStationService = fuelStationService;
    }

    @PostMapping
    public ResponseEntity<FuelStationDTO> save( @RequestBody  FuelStationDTO fuelStationDTO) {
        FuelStationDTO savedFuelStation = fuelStationService.save(fuelStationDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFuelStation);
    }


    @PutMapping
    public ResponseEntity<FuelStationDTO> update(@RequestBody  FuelStationDTO fuelStationDTO) {
        FuelStationDTO updatedFuelStation = fuelStationService.update(fuelStationDTO);
        return ResponseEntity.ok(updatedFuelStation);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedFuelStation = fuelStationService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedFuelStation);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<FuelStationDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<FuelStationDTO> fuelStations = fuelStationService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(fuelStations);
    }


    @GetMapping("/all")
    public ResponseEntity<List<FuelStationDTO>> findAll() {
        return ResponseEntity.ok(fuelStationService.findAll());
    }

}
