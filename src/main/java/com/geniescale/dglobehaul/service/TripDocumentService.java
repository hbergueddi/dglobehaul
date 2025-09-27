package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FileStorage;
import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.TripDocumentDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.TripDocumentMapper;
import com.geniescale.dglobehaul.model.TripDocument;
import com.geniescale.dglobehaul.repository.TripDocumentRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class TripDocumentService {
    private final TripDocumentRepository tripDocumentRepository;
    private final TripDocumentMapper tripDocumentMapper;

    public TripDocumentService(TripDocumentRepository tripDocumentRepository, TripDocumentMapper tripDocumentMapper) {
        this.tripDocumentMapper = tripDocumentMapper;
        this.tripDocumentRepository = tripDocumentRepository;
    }

    public TripDocumentDTO save(TripDocumentDTO tripDocumentDTO, MultipartFile file) {
        TripDocument tripDocument = tripDocumentMapper.toEntity(tripDocumentDTO);
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/tripDocs");
        String fileName = fileStorage.storeFile(file);
        tripDocument.setUrl(fileName);
        TripDocument saveTripDocument = tripDocumentRepository.save(tripDocument);
        return tripDocumentMapper.toDto(saveTripDocument);
    }

    public TripDocumentDTO findById(Integer id) {
        Optional<TripDocument> tripDocument = tripDocumentRepository.findById(id);
        if (!tripDocument.isPresent()) {
            throw new EntityNotFoundException("TripDocument not found");
        }
        return tripDocumentMapper.toDto(tripDocument.get());
    }

    public TripDocumentDTO update(TripDocumentDTO tripDocumentDTO, MultipartFile file) {
        Optional<TripDocument> tripDocument = tripDocumentRepository.findById(tripDocumentDTO.getId());
        if (!tripDocument.isPresent()) {
            throw new EntityNotFoundException("TripDocument not found");
        }
        TripDocument tripDocumentToUpdate = tripDocumentMapper.toEntity(tripDocumentDTO);
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/tripDocs");
        String fileName = fileStorage.storeFile(file);
        tripDocumentToUpdate.setUrl(fileName);
        return tripDocumentMapper.toDto(tripDocumentRepository.save(tripDocumentToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<TripDocument> tripDocument = tripDocumentRepository.findById(id);
        if (!tripDocument.isPresent()) {
            throw new EntityNotFoundException("TripDocument not found");
        }
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/tripDocs");
        fileStorage.deleteFile(tripDocument.get().getUrl());
        tripDocumentRepository.delete(tripDocument.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<TripDocumentDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<TripDocument> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<TripDocument> page = tripDocumentRepository.findAll(spec, pageable);
        return page.map(tripDocumentMapper::toDto);
    }

    public List<TripDocumentDTO> findAll() {
        return tripDocumentMapper.toDtos(tripDocumentRepository.findAll());
    }
}
