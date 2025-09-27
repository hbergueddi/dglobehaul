package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.MenuDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.MenuService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/menus")
public class MenuController {
    public final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping
    public ResponseEntity<MenuDTO> save( @RequestBody  MenuDTO menuDTO) {
        MenuDTO savedMenu = menuService.save(menuDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMenu);
    }


    @PutMapping
    public ResponseEntity<MenuDTO> update(@RequestBody  MenuDTO menuDTO) {
        MenuDTO updatedMenu = menuService.update(menuDTO);
        return ResponseEntity.ok(updatedMenu);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedMenu = menuService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedMenu);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<MenuDTO>> searchMenus(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");

        // Appeler le service avec les filtres et pageable
        Page<MenuDTO> result = menuService.findAllWithFilters(filters, pageable);

        return ResponseEntity.ok(result);
    }

    @GetMapping("/all")
    public ResponseEntity<List<MenuDTO>> findAll() {
        return ResponseEntity.ok(menuService.findAll());
    }

}
