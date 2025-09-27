package com.geniescale.dglobehaul.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.geniescale.dglobehaul.dto.DriverDocDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.dto.VehicleDocDTO;
import com.geniescale.dglobehaul.service.VehicleDocService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicle-docs")
public class VehicleDocController {

    private final VehicleDocService vehicleDocService;

    public VehicleDocController(VehicleDocService vehicleDocService) {
        this.vehicleDocService = vehicleDocService;
    }

    // Upload etablissement d'un document pour un vehicule
    @PostMapping
    public ResponseEntity<VehicleDocDTO> save(
            @RequestPart("vehicleDoc") String vehicleDocString,
            @RequestPart("file") MultipartFile file) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        VehicleDocDTO vehicleDocDTO = mapper.readValue(vehicleDocString, VehicleDocDTO.class);
        VehicleDocDTO savedDoc = vehicleDocService.save(vehicleDocDTO, file);
        return ResponseEntity.ok(savedDoc);
    }

    // Modification d'un document existant

    @PutMapping
    public ResponseEntity<VehicleDocDTO> update(
            @RequestPart("vehicleDoc") String vehicleDocString,
            @RequestPart("file") MultipartFile file) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        VehicleDocDTO vehicleDocDTO = mapper.readValue(vehicleDocString, VehicleDocDTO.class);
        VehicleDocDTO updatedDoc = vehicleDocService.update(vehicleDocDTO, file);
        return ResponseEntity.ok(updatedDoc);
    }

    // Suppression d'un document par ID
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage> delete(@PathVariable Integer id) {
        ResponseMessage response = vehicleDocService.delete(id);
        return ResponseEntity.ok(response);
    }


    //Recherche d'un document par ID
    @GetMapping("/{id}")
    public ResponseEntity<VehicleDocDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(vehicleDocService.findById(id));
    }

    //Liste des documents pour un vehicule

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<VehicleDocDTO>> findAllByVehicleId(@PathVariable Integer vehicleId) {
        return ResponseEntity.ok(vehicleDocService.findAllByDriverId(vehicleId));
    }
}
