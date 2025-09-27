package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FileStorage;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.DriverDocDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.DriverDocMapper;
import com.geniescale.dglobehaul.model.DriverDoc;
import com.geniescale.dglobehaul.repository.DocTypeRepository;
import com.geniescale.dglobehaul.repository.DriverDocRepository;
import com.geniescale.dglobehaul.repository.DriverRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DriverDocService {

    private final DriverDocRepository driverDocRepository;

    private final DriverRepository driverRepository;

    private final DocTypeRepository docTypeRepository;
    private final DriverDocMapper driverDocMapper;

    public DriverDocService(DriverDocRepository driverDocRepository, DriverDocMapper driverDocMapper, DriverRepository driverRepository, DocTypeRepository docTypeRepository) {
        this.driverRepository = driverRepository;
        this.docTypeRepository = docTypeRepository;
        this.driverDocRepository = driverDocRepository;
        this.driverDocMapper = driverDocMapper;
    }

    public DriverDocDTO save(DriverDocDTO driverDocDTO, MultipartFile file) {
        DriverDoc driverDoc = driverDocMapper.toEntity(driverDocDTO);
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/driverDocs");
        String fileName = fileStorage.storeFile(file);
        driverDoc.setUrl(fileName);
        driverDoc.setDriver(driverRepository.findById(driverDocDTO.getDriverDTO().getId()).get());
        driverDoc.setDocType(docTypeRepository.findById(driverDocDTO.getDocTypeDTO().getId()).get());
        DriverDoc savedDriverDoc = driverDocRepository.save(driverDoc);
        return driverDocMapper.toDto(savedDriverDoc);
    }

    public DriverDocDTO update(DriverDocDTO driverDocDTO, MultipartFile file) {
        Optional<DriverDoc> optionalDriverDoc = driverDocRepository.findById(driverDocDTO.getId());
        if (!optionalDriverDoc.isPresent()) {
            throw new EntityNotFoundException("Driver not found");
        }
        DriverDoc driverDoc = driverDocMapper.toEntity(driverDocDTO);
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/driverDocs");
        String fileName = fileStorage.storeFile(file);
        driverDoc.setUrl(fileName);
        driverDoc.setDriver(driverRepository.findById(driverDocDTO.getDriverDTO().getId()).get());
        driverDoc.setDocType(docTypeRepository.findById(driverDocDTO.getDocTypeDTO().getId()).get());

        DriverDoc updatedDriverDoc = driverDocRepository.save(driverDoc);
        return driverDocMapper.toDto(updatedDriverDoc);
    }
    public ResponseMessage delete(Integer driverDocId) {
        Optional<DriverDoc> driverDoc = driverDocRepository.findById(driverDocId);
        if (!driverDoc.isPresent()) {
            throw new EntityNotFoundException("Driver not found");
        }

        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/driverDocs");
        fileStorage.deleteFile(driverDoc.get().getUrl());
        driverDocRepository.delete(driverDoc.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public List<DriverDocDTO> findAllByDriverId(Integer driverId) {
        return driverDocMapper.toDtos(driverDocRepository.findAllByDriverId(driverId));
    }
    public DriverDocDTO findById(Integer driverDocId) {
        Optional<DriverDoc> driverDoc = driverDocRepository.findById(driverDocId);
        if (!driverDoc.isPresent()) {
            throw new EntityNotFoundException("Driver not found");
        }
        return driverDocMapper.toDto(driverDoc.get());
    }
}
