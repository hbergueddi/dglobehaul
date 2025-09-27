package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.UnitDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.UnitService;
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
@RequestMapping("/api/v1/units")
public class UnitController {
    public final UnitService unitService;

    public UnitController(UnitService unitService) {
        this.unitService = unitService;
    }

    @PostMapping
    public ResponseEntity<UnitDTO> save( @RequestBody  UnitDTO unitDTO) {
        UnitDTO savedUnit = unitService.save(unitDTO);
        System.out.println("savedUnit = " + "savedUnit------->");
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUnit);
    }


    @PutMapping
    public ResponseEntity<UnitDTO> update(@RequestBody  UnitDTO unitDTO) {
        UnitDTO updatedUnit = unitService.update(unitDTO);
        return ResponseEntity.ok(updatedUnit);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedUnit = unitService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedUnit);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<UnitDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<UnitDTO> units = unitService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(units);
    }

    @GetMapping("/all")
    public ResponseEntity<List<UnitDTO>> findAll() {
        return ResponseEntity.ok(unitService.findAll());
    }

}
