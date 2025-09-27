package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.CreateRoleRequest;
import com.geniescale.dglobehaul.dto.RoleDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.dto.UpdateRoleRequest;
import com.geniescale.dglobehaul.service.RoleService;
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
@RequestMapping("/api/v1/roles")
public class RoleController {
    public final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<RoleDTO> save( @RequestBody CreateRoleRequest createRoleRequest) {
        RoleDTO savedRole = roleService.save(createRoleRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRole);
    }


    @PutMapping
    public ResponseEntity<RoleDTO> update(@RequestBody UpdateRoleRequest updateRoleRequest) {
        RoleDTO updatedRole = roleService.update(updateRoleRequest);
        return ResponseEntity.ok(updatedRole);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedRole = roleService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedRole);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<RoleDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<RoleDTO> roles = roleService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(roles);
    }

    @GetMapping("/all")
    public ResponseEntity<List<RoleDTO>> findAll() {
        return ResponseEntity.ok(roleService.findAll());
    }

}
