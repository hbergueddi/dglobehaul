package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.VehicleDTO;
import com.geniescale.dglobehaul.service.VehicleService;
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
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    /**
     * Enregistrement d'un véhicule
     */
    @PostMapping
    public ResponseEntity<VehicleDTO> save(@RequestBody VehicleDTO vehicleDTO) {
        VehicleDTO savedVehicle = vehicleService.save(vehicleDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedVehicle);
    }

    /**
     * Mise à jour d'un véhicule existant
     */
    @PutMapping()
    public ResponseEntity<VehicleDTO> update(
            @RequestBody VehicleDTO vehicleDTO) {
        VehicleDTO updatedVehicle = vehicleService.update(vehicleDTO);
        return ResponseEntity.ok(updatedVehicle);
    }

    /**
     * Suppression d'un véhicule
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        vehicleService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Récupérer un véhicule par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<VehicleDTO> getById(@PathVariable Integer id) {
        VehicleDTO vehicle = vehicleService.getById(id);
        return ResponseEntity.ok(vehicle);
    }

    /**
     * Liste paginée des véhicules avec filtres
     */
    @GetMapping("/search")
    public ResponseEntity<Page<VehicleDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<VehicleDTO> resultPage = vehicleService.findAllWithFilters(filters != null ? filters : Map.of(), pageable);
        return ResponseEntity.ok(resultPage);
    }

    @GetMapping("/all")
    public ResponseEntity<List<VehicleDTO>> findAll() {
        List<VehicleDTO> vehicles = vehicleService.findAll();
        return ResponseEntity.ok(vehicles);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<VehicleDTO>> findAllByVehicleTypeId(@PathVariable Integer type) {
        List<VehicleDTO> vehicles = vehicleService.findAllByVehicleTypeId(type);
        return ResponseEntity.ok(vehicles);
    }
}
