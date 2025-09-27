package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.StatusDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.dto.StatusDTO;
import com.geniescale.dglobehaul.service.StatusService;
import com.geniescale.dglobehaul.service.StatusService;
import jakarta.validation.Valid;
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
@RequestMapping("/api/v1/status")
public class StatusController {
    
    public final StatusService statusService;

    public StatusController(StatusService statusService) {
        this.statusService = statusService;
    }

    @PostMapping
    public ResponseEntity<StatusDTO> save(@Valid  @RequestBody  StatusDTO statusDTO) {
        StatusDTO savedStatus = statusService.save(statusDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStatus);
    }


    @PutMapping
    public ResponseEntity<StatusDTO> update(@RequestBody  StatusDTO statusDTO) {
        StatusDTO updatedStatus = statusService.update(statusDTO);
        return ResponseEntity.ok(updatedStatus);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedStatus = statusService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedStatus);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<StatusDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<StatusDTO> status = statusService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/all")
    public ResponseEntity<List<StatusDTO>> findAll() {
        return ResponseEntity.ok(statusService.findAll());
    }

    @GetMapping("/all/{category}")
    public ResponseEntity<List<StatusDTO>> findAllByCategory(@PathVariable Integer category) {
        return ResponseEntity.ok(statusService.findAllByCategory(category));
    }

}
