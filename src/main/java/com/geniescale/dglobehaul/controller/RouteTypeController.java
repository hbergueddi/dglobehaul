package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.RouteTypeDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.RouteTypeService;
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
@RequestMapping("/api/v1/route-types")
public class RouteTypeController {
    public final RouteTypeService routeTypeService;

    public RouteTypeController(RouteTypeService routeTypeService) {
        this.routeTypeService = routeTypeService;
    }

    @PostMapping
    public ResponseEntity<RouteTypeDTO> save( @RequestBody  RouteTypeDTO routeTypeDTO) {
        RouteTypeDTO savedRouteType = routeTypeService.save(routeTypeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRouteType);
    }


    @PutMapping
    public ResponseEntity<RouteTypeDTO> update(@RequestBody  RouteTypeDTO routeTypeDTO) {
        RouteTypeDTO updatedRouteType = routeTypeService.update(routeTypeDTO);
        return ResponseEntity.ok(updatedRouteType);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedRouteType = routeTypeService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedRouteType);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<RouteTypeDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<RouteTypeDTO> routeTypes = routeTypeService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(routeTypes);
    }

    @GetMapping("/all")
    public ResponseEntity<List<RouteTypeDTO>> findAll() {
        return ResponseEntity.ok(routeTypeService.findAll());
    }

}
