package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.BreakdownService;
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
@RequestMapping("/api/v1/breakdowns")
public class BreakdownController {
    public final BreakdownService breakdownService;

    public BreakdownController(BreakdownService breakdownService) {
        this.breakdownService = breakdownService;
    }

    @PostMapping
    public ResponseEntity<BreakdownDTO> save( @RequestBody  BreakdownDTO breakdownDTO) {
        BreakdownDTO savedBreakdown = breakdownService.save(breakdownDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBreakdown);
    }


    @PutMapping
    public ResponseEntity<BreakdownDTO> update(@RequestBody  BreakdownDTO breakdownDTO) {
        BreakdownDTO updatedBreakdown = breakdownService.update(breakdownDTO);
        return ResponseEntity.ok(updatedBreakdown);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedBreakdown = breakdownService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedBreakdown);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<BreakdownDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<BreakdownDTO> breakdowns = breakdownService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(breakdowns);
    }

    @GetMapping("/all")
    public ResponseEntity<List<BreakdownDTO>> findAll() {
        return ResponseEntity.ok(breakdownService.findAll());
    }

}
