package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.ClientProductDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.ClientProductService;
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
@RequestMapping("/api/v1/client-products")
public class ClientProductController {
    public final ClientProductService clientProductService;

    public ClientProductController(ClientProductService clientProductService) {
        this.clientProductService = clientProductService;
    }

    @PostMapping
    public ResponseEntity<ClientProductDTO> save( @RequestBody  ClientProductDTO clientProductDTO) {
        ClientProductDTO savedClientProduct = clientProductService.save(clientProductDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedClientProduct);
    }


    @PutMapping
    public ResponseEntity<ClientProductDTO> update(@RequestBody  ClientProductDTO clientProductDTO) {
        ClientProductDTO updatedClientProduct = clientProductService.update(clientProductDTO);
        return ResponseEntity.ok(updatedClientProduct);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedClientProduct = clientProductService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedClientProduct);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ClientProductDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<ClientProductDTO> clientProducts = clientProductService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(clientProducts);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ClientProductDTO>> findAll() {
        return ResponseEntity.ok(clientProductService.findAll());
    }
    @GetMapping("/all/{clientId}")
    public ResponseEntity<List<ClientProductDTO>> findAllByClientId(@PathVariable Integer clientId) {
        return ResponseEntity.ok(clientProductService.findAllByClientId(clientId));
    }

}
