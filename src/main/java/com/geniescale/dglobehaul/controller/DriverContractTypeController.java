package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.DriverContractTypeDTO;
import com.geniescale.dglobehaul.model.DriverContractType;
import com.geniescale.dglobehaul.service.DriverContractTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver-contract-types")
public class DriverContractTypeController {
   private final DriverContractTypeService driverContractTypeService;

    public DriverContractTypeController(DriverContractTypeService driverContractTypeService) {
        this.driverContractTypeService = driverContractTypeService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<DriverContractTypeDTO>> findAll() {
        return ResponseEntity.ok(driverContractTypeService.findAll());

    }


}
