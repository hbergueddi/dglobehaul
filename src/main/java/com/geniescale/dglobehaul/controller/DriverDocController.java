package com.geniescale.dglobehaul.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.geniescale.dglobehaul.dto.DriverDocDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.DriverDocService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver-docs")
public class DriverDocController {

    private final DriverDocService driverDocService;

    public DriverDocController(DriverDocService driverDocService) {
        this.driverDocService = driverDocService;
    }

    /**
     * Upload et création d'un document pour un conducteur
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DriverDocDTO> save (
            @RequestPart("driverDoc") String driverDocString,
            @RequestPart("file") MultipartFile file) throws JsonProcessingException {

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        DriverDocDTO driverDocDTO = mapper.readValue(driverDocString, DriverDocDTO.class);

        DriverDocDTO savedDoc = driverDocService.save(driverDocDTO, file);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDoc);
    }

    /**
     * Modification d'un document existant
     */
    @PutMapping("")
    public ResponseEntity<DriverDocDTO> update(
            @RequestPart("driverDoc") DriverDocDTO driverDocDTO,
            @RequestPart("file") MultipartFile file) {
        DriverDocDTO updatedDoc = driverDocService.update(driverDocDTO, file);
        return ResponseEntity.ok(updatedDoc);
    }

    /**
     * Suppression d'un document par ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage> delete(@PathVariable Integer id) {
        ResponseMessage response = driverDocService.delete(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Liste des documents pour un conducteur
     */
    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<DriverDocDTO>> findAllByDriverId(@PathVariable Integer driverId) {
        List<DriverDocDTO> docs = driverDocService.findAllByDriverId(driverId);
        return ResponseEntity.ok(docs);
    }

    /**
     * Récupérer un document par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<DriverDocDTO> getById(@PathVariable Integer id) {
        DriverDocDTO driverDocDTO = driverDocService.findById(id);
        return ResponseEntity.ok(driverDocDTO);
    }
}