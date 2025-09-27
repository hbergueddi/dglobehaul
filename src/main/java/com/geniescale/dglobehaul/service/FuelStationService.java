package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.FuelStationDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.FuelStationMapper;
import com.geniescale.dglobehaul.model.FuelStation;
import com.geniescale.dglobehaul.repository.FuelStationRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class FuelStationService {
    private final FuelStationRepository fuelStationRepository;
    private final FuelStationMapper fuelStationMapper;

    public FuelStationService(FuelStationRepository fuelStationRepository, FuelStationMapper fuelStationMapper) {
        this.fuelStationMapper = fuelStationMapper;
        this.fuelStationRepository = fuelStationRepository;
    }

    public FuelStationDTO save(FuelStationDTO fuelStationDTO) {
        FuelStation fuelStation = fuelStationRepository.save(fuelStationMapper.toEntity(fuelStationDTO));
        return fuelStationMapper.toDto(fuelStation);
    }

    public FuelStationDTO findById(Integer id) {
        Optional<FuelStation> fuelStation = fuelStationRepository.findById(id);
        if (!fuelStation.isPresent()) {
            throw new EntityNotFoundException("FuelStation not found");
        }
        return fuelStationMapper.toDto(fuelStation.get());
    }

    public FuelStationDTO update(FuelStationDTO fuelStationDTO) {
        Optional<FuelStation> fuelStation = fuelStationRepository.findById(fuelStationDTO.getId());
        if (!fuelStation.isPresent()) {
            throw new EntityNotFoundException("FuelStation not found");
        }
        FuelStation fuelStationToUpdate = fuelStationMapper.toEntity(fuelStationDTO);
        return fuelStationMapper.toDto(fuelStationRepository.save(fuelStationToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<FuelStation> FuelStation = fuelStationRepository.findById(id);
        if (!FuelStation.isPresent()) {
            throw new EntityNotFoundException("FuelStation not found");
        }
        fuelStationRepository.delete(FuelStation.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<FuelStationDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<FuelStation> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<FuelStation> page = fuelStationRepository.findAll(spec, pageable);
        return page.map(fuelStationMapper::toDto);
    }
    public List<FuelStationDTO> findAll() {
        return fuelStationMapper.toDtos(fuelStationRepository.findAll());
    }
}
