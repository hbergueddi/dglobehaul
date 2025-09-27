package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.ClientContractDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.ClientContractService;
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
@RequestMapping("/api/v1/client-contracts")
public class ClientContractController {
    public final ClientContractService clientContractService;

    public ClientContractController(ClientContractService clientContractService) {
        this.clientContractService = clientContractService;
    }

    @PostMapping
    public ResponseEntity<ClientContractDTO> save( @RequestBody  ClientContractDTO clientContractDTO) {
        ClientContractDTO savedClientContract = clientContractService.save(clientContractDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedClientContract);
    }


    @PutMapping
    public ResponseEntity<ClientContractDTO> update(@RequestBody  ClientContractDTO clientContractDTO) {
        ClientContractDTO updatedClientContract = clientContractService.update(clientContractDTO);
        return ResponseEntity.ok(updatedClientContract);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedClientContract = clientContractService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedClientContract);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ClientContractDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<ClientContractDTO> clientContracts = clientContractService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(clientContracts);
    }

    @GetMapping("/all")
    public ResponseEntity<List<ClientContractDTO>> findAll() {
        return ResponseEntity.ok(clientContractService.findAll());
    }

}
