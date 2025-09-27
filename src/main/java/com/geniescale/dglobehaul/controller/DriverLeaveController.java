package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.DriverLeaveDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.DriverLeaveService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/driver-leaves")
public class DriverLeaveController {

    private final DriverLeaveService driverLeaveService;

    public DriverLeaveController(DriverLeaveService driverLeaveService) {
        this.driverLeaveService = driverLeaveService;
    }
// Create a new Driver leave
    @PostMapping
    public ResponseEntity<DriverLeaveDTO> save(@RequestBody @Valid DriverLeaveDTO dto) {
        DriverLeaveDTO saved = driverLeaveService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
// Update an existing Driver leave
    @PutMapping
    public ResponseEntity<DriverLeaveDTO> update( @RequestBody @Valid DriverLeaveDTO dto) {
        DriverLeaveDTO updated = driverLeaveService.update(dto);
        return ResponseEntity.ok(updated);
    }
// Delete Driver leave
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage> delete(@PathVariable Integer id) {
        ResponseMessage response = driverLeaveService.delete(id);
        return ResponseEntity.ok(response);
    }

    // Get Driver leave by id
    @GetMapping("/{id}")
    public ResponseEntity<DriverLeaveDTO> getById(@PathVariable Integer id) {
        DriverLeaveDTO dto = driverLeaveService.getById(id);
        return ResponseEntity.ok(dto);
    }
// Get paged list of Driver leaves with filters
    @GetMapping("/search")
    public ResponseEntity<Page<DriverLeaveDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<DriverLeaveDTO> result = driverLeaveService.findAll(filters != null ? filters : Map.of(), pageable);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/all")
    public ResponseEntity<List<DriverLeaveDTO>> findAll() {
        return ResponseEntity.ok(driverLeaveService.findAll());
    }
}

