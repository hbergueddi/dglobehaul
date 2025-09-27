package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.DriverDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    // Create a new Driver with docs upload
    @PostMapping()
    public ResponseEntity<DriverDTO> save(
            @Valid @RequestBody DriverDTO driverDTO) throws IOException {
        DriverDTO savedDriver = driverService.save(driverDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDriver);
    }

    // Update an existing Driver with docs upload
    @PutMapping()
    public ResponseEntity<DriverDTO> update(
            @RequestPart("driver") DriverDTO driverDTO) throws IOException {
        DriverDTO updatedDriver = driverService.update(driverDTO);
        return ResponseEntity.status(HttpStatus.OK).body(updatedDriver);
    }

    // Delete driver by id
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage> delete(@PathVariable Integer id) {
        ResponseMessage updatedDriver =  driverService.deleteDriver(id);
        return ResponseEntity.status(HttpStatus.OK).body(updatedDriver);
    }

    // Get driver by id
    @GetMapping("/{id}")
    public ResponseEntity<DriverDTO> findById(@PathVariable Integer id) {
        DriverDTO driverDTO = driverService.getDriverDtoById(id);
        return ResponseEntity.ok(driverDTO);
    }

    // Get paged list of drivers with filters
    @GetMapping("/search")
    public ResponseEntity<Page<DriverDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<DriverDTO> pageDriver = driverService.findAllWithFilters(filters, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(pageDriver);
    }

    @GetMapping("/all")
    public ResponseEntity<List<DriverDTO>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(driverService.findAll());
    }
}