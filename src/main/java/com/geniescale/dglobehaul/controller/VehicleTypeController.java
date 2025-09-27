package com.geniescale.dglobehaul.controller;


import com.geniescale.dglobehaul.dto.VehicleTypeDTO;
import com.geniescale.dglobehaul.service.VehicleTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicle-types")
@CrossOrigin // Ajoute cette annotation si tu gères le CORS
public class VehicleTypeController {

    private final VehicleTypeService vehicleTypeService;

    public VehicleTypeController(VehicleTypeService vehicleTypeService) {
        this.vehicleTypeService = vehicleTypeService;
    }

    @GetMapping
    public ResponseEntity<List<VehicleTypeDTO>> getAllVehicleTypes() {
        List<VehicleTypeDTO> vehicleTypes = vehicleTypeService.findAll();
        return ResponseEntity.ok(vehicleTypes);
    }
}
