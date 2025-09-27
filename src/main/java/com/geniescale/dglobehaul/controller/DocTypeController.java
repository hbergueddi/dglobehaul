package com.geniescale.dglobehaul.controller;

import com.geniescale.dglobehaul.dto.DocTypeDTO;
import com.geniescale.dglobehaul.dto.DocTypeDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.service.DocTypeService;
import com.geniescale.dglobehaul.service.DocTypeService;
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
@RequestMapping("/api/v1/doc-types")
public class DocTypeController {
    public final DocTypeService docTypeService;

    public DocTypeController(DocTypeService docTypeService) {
        this.docTypeService = docTypeService;
    }

    @PostMapping
    public ResponseEntity<DocTypeDTO> save(@RequestBody DocTypeDTO docTypeDTO) {
        DocTypeDTO savedDocType = docTypeService.save(docTypeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDocType);
    }


    @PutMapping
    public ResponseEntity<DocTypeDTO> update(@RequestBody  DocTypeDTO docTypeDTO) {
        DocTypeDTO updatedDocType = docTypeService.update(docTypeDTO);
        return ResponseEntity.ok(updatedDocType);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage>  delete(@PathVariable  Integer id) {
        ResponseMessage deletedDocType = docTypeService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body(deletedDocType);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<DocTypeDTO>> findAll(
            @RequestParam Map<String, String> allParams,
            Pageable pageable // injecté automatiquement par Spring (page, size, sort)
    ) {
        // Supprimer les paramètres spécifiques à la pagination et au tri
        Map<String, String> filters = new HashMap<>(allParams);
        filters.remove("page");
        filters.remove("size");
        filters.remove("sort");
        Page<DocTypeDTO> docTypes = docTypeService.findAllWithFilters(filters, pageable);
        return ResponseEntity.ok(docTypes);
    }

    @GetMapping("/all")
    public ResponseEntity<List<DocTypeDTO>> findAll() {
        return ResponseEntity.ok(docTypeService.findAll());
    }


}
