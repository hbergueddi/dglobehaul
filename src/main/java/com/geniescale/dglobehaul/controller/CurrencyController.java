package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.CurrencyDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.CurrencyService;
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
@RequestMapping("/api/v1/currencies")
public class CurrencyController {
    public final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @PostMapping
    public ResponseEntity<CurrencyDTO> save( @RequestBody  CurrencyDTO currencyDTO) {
        CurrencyDTO savedCurrency = currencyService.save(currencyDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCurrency);
    }


    @PutMapping
    public ResponseEntity<CurrencyDTO> update(@RequestBody  CurrencyDTO currencyDTO) {
        CurrencyDTO updatedCurrency = currencyService.update(currencyDTO);
        return ResponseEntity.ok(updatedCurrency);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedCurrency = currencyService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedCurrency);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<CurrencyDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<CurrencyDTO> currencies = currencyService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(currencies);
    }

    @GetMapping("/all")
    public ResponseEntity<List<CurrencyDTO>> findAll() {
        return ResponseEntity.ok(currencyService.findAll());
    }

}
