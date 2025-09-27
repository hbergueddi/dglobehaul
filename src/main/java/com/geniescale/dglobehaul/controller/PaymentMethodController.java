package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.PaymentMethodDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.PaymentMethodService;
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
@RequestMapping("/api/v1/payment-methods")
public class PaymentMethodController {
    public final PaymentMethodService paymentMethodService;

    public PaymentMethodController(PaymentMethodService paymentMethodService) {
        this.paymentMethodService = paymentMethodService;
    }

    @PostMapping
    public ResponseEntity<PaymentMethodDTO> save( @RequestBody  PaymentMethodDTO paymentMethodDTO) {
        PaymentMethodDTO savedPaymentMethod = paymentMethodService.save(paymentMethodDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPaymentMethod);
    }


    @PutMapping
    public ResponseEntity<PaymentMethodDTO> update(@RequestBody  PaymentMethodDTO paymentMethodDTO) {
        PaymentMethodDTO updatedPaymentMethod = paymentMethodService.update(paymentMethodDTO);
        return ResponseEntity.ok(updatedPaymentMethod);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedPaymentMethod = paymentMethodService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedPaymentMethod);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<PaymentMethodDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<PaymentMethodDTO> paymentMethods = paymentMethodService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(paymentMethods);
    }

    @GetMapping("/all")
    public ResponseEntity<List<PaymentMethodDTO>> findAll() {
        return ResponseEntity.ok(paymentMethodService.findAll());
    }

}
