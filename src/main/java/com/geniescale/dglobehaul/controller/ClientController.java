package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.ClientDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.ClientService;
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
@RequestMapping("/api/v1/clients")
public class ClientController {
    public final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    public ResponseEntity<ClientDTO> save( @RequestBody  ClientDTO clientDTO) {
        ClientDTO savedClient = clientService.save(clientDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedClient);
    }


    @PutMapping
    public ResponseEntity<ClientDTO> update(@RequestBody  ClientDTO clientDTO) {
        ClientDTO updatedClient = clientService.update(clientDTO);
        return ResponseEntity.ok(updatedClient);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedClient = clientService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedClient);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ClientDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<ClientDTO> Clients = clientService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(Clients);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ClientDTO>> findAll() {
        return ResponseEntity.ok(clientService.findAll());
    } // <--->

}
