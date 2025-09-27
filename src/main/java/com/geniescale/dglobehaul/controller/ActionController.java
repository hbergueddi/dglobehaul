package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.ActionDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.ActionService;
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
@RequestMapping("/api/v1/actions")
public class ActionController {
    public final ActionService actionService;

    public ActionController(ActionService actionService) {
        this.actionService = actionService;
    }

    @PostMapping
    public ResponseEntity<ActionDTO> save( @RequestBody  ActionDTO actionDTO) {
        ActionDTO savedAction = actionService.save(actionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAction);
    }


    @PutMapping
    public ResponseEntity<ActionDTO> update(@RequestBody  ActionDTO actionDTO) {
        ActionDTO updatedAction = actionService.update(actionDTO);
        return ResponseEntity.ok(updatedAction);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedAction = actionService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedAction);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ActionDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<ActionDTO> actions = actionService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(actions);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ActionDTO>> findAll() {
        return ResponseEntity.ok(actionService.findAll());
    }

}
