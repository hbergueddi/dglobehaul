package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FileStorage;
import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.FuelConsumptionDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.FuelConsumptionMapper;
import com.geniescale.dglobehaul.model.FuelConsumption;
import com.geniescale.dglobehaul.repository.FuelConsumptionRepository;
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
public class FuelConsumptionService {
    private final FuelConsumptionRepository fuelConsumptionRepository;
    private final FuelConsumptionMapper fuelConsumptionMapper;

    public FuelConsumptionService(FuelConsumptionRepository fuelConsumptionRepository, FuelConsumptionMapper fuelConsumptionMapper) {
        this.fuelConsumptionMapper = fuelConsumptionMapper;
        this.fuelConsumptionRepository = fuelConsumptionRepository;
    }

    public FuelConsumptionDTO save(FuelConsumptionDTO fuelConsumptionDTO, MultipartFile file) {
        FuelConsumption fuelConsumption = fuelConsumptionRepository.save(fuelConsumptionMapper.toEntity(fuelConsumptionDTO));
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/fuelDocs");
        String fileName = fileStorage.storeFile(file);
        fuelConsumption.setUrl(fileName);
        return fuelConsumptionMapper.toDto(fuelConsumption);
    }

    public FuelConsumptionDTO findById(Integer id) {
        Optional<FuelConsumption> fuelConsumption = fuelConsumptionRepository.findById(id);
        if (!fuelConsumption.isPresent()) {
            throw new EntityNotFoundException("FuelConsumption not found");
        }
        return fuelConsumptionMapper.toDto(fuelConsumption.get());
    }

    public FuelConsumptionDTO update(FuelConsumptionDTO fuelConsumptionDTO,MultipartFile file) {
        Optional<FuelConsumption> fuelConsumption = fuelConsumptionRepository.findById(fuelConsumptionDTO.getId());
        if (!fuelConsumption.isPresent()) {
            throw new EntityNotFoundException("FuelConsumption not found");
        }
        FuelConsumption fuelConsumptionToUpdate = fuelConsumptionMapper.toEntity(fuelConsumptionDTO);
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/fuelDocs");
        String fileName = fileStorage.storeFile(file);
        fuelConsumptionToUpdate.setUrl(fileName);
        return fuelConsumptionMapper.toDto(fuelConsumptionRepository.save(fuelConsumptionToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<FuelConsumption> fuelConsumption = fuelConsumptionRepository.findById(id);
        if (!fuelConsumption.isPresent()) {
            throw new EntityNotFoundException("FuelConsumption not found");
        }
        FileStorage fileStorage = new FileStorage("src/main/resources/uploads/fuelDocs");
        fileStorage.deleteFile(fuelConsumption.get().getUrl());
        fuelConsumptionRepository.delete(fuelConsumption.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<FuelConsumptionDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<FuelConsumption> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<FuelConsumption> page = fuelConsumptionRepository.findAll(spec, pageable);
        return page.map(fuelConsumptionMapper::toDto);
    }

    public List<FuelConsumptionDTO> findAll() {
        return fuelConsumptionMapper.toDtos(fuelConsumptionRepository.findAll());
    }
}
