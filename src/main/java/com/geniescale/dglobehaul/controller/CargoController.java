package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.CargoDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.CargoService;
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
@RequestMapping("/api/v1/cargos")
public class CargoController {
    public final CargoService cargoService;

    public CargoController(CargoService cargoService) {
        this.cargoService = cargoService;
    }

    @PostMapping
    public ResponseEntity<CargoDTO> save( @RequestBody  CargoDTO cargoDTO) {
        CargoDTO savedCargo = cargoService.save(cargoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCargo);
    }


    @PutMapping
    public ResponseEntity<CargoDTO> update(@RequestBody  CargoDTO cargoDTO) {
        CargoDTO updatedCargo = cargoService.update(cargoDTO);
        return ResponseEntity.ok(updatedCargo);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedCargo = cargoService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedCargo);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<CargoDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<CargoDTO> cargos = cargoService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(cargos);
    }

    @GetMapping("/all")
    public ResponseEntity<List<CargoDTO>> findAll() {
        return ResponseEntity.ok(cargoService.findAll());
    }

}
