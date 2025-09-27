package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.VehicleMileageLogDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.VehicleMileageLogService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/vehicle-mileage-logs")
public class VehicleMileageLogController {
    public final VehicleMileageLogService vehicleMileageLogService;

    public VehicleMileageLogController(VehicleMileageLogService vehicleMileageLogService) {
        this.vehicleMileageLogService = vehicleMileageLogService;
    }

    @PostMapping
    public ResponseEntity<VehicleMileageLogDTO> save( @RequestBody  VehicleMileageLogDTO VehicleMileageLogDTO) {
        VehicleMileageLogDTO savedVehicleMileageLog = vehicleMileageLogService.save(VehicleMileageLogDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedVehicleMileageLog);
    }


    @PutMapping
    public ResponseEntity<VehicleMileageLogDTO> update(@RequestBody  VehicleMileageLogDTO VehicleMileageLogDTO) {
        VehicleMileageLogDTO updatedVehicleMileageLog = vehicleMileageLogService.update(VehicleMileageLogDTO);
        return ResponseEntity.ok(updatedVehicleMileageLog);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedVehicleMileageLog = vehicleMileageLogService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedVehicleMileageLog);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<VehicleMileageLogDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<VehicleMileageLogDTO> VehicleMileageLogs = vehicleMileageLogService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(VehicleMileageLogs);
    }

}
