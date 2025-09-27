package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.MaintenanceInterventionDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.MaintenanceInterventionMapper;
import com.geniescale.dglobehaul.model.MaintenanceIntervention;
import com.geniescale.dglobehaul.repository.MaintenanceInterventionRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Service
public class MaintenanceInterventionService {
    private final MaintenanceInterventionRepository maintenanceInterventionRepository;
    private final MaintenanceInterventionMapper maintenanceInterventionMapper;

  public MaintenanceInterventionService(MaintenanceInterventionRepository maintenanceInterventionRepository, MaintenanceInterventionMapper maintenanceInterventionMapper) {
      this.maintenanceInterventionRepository = maintenanceInterventionRepository;
      this.maintenanceInterventionMapper = maintenanceInterventionMapper;
  }


    public MaintenanceInterventionDTO save(MaintenanceInterventionDTO maintenanceInterventionDTO) {
        MaintenanceIntervention maintenanceIntervention = maintenanceInterventionRepository.save(maintenanceInterventionMapper.toEntity(maintenanceInterventionDTO));
        return maintenanceInterventionMapper.toDto(maintenanceIntervention);
    }

    public MaintenanceInterventionDTO findById(Integer id) {
        Optional<MaintenanceIntervention> maintenanceIntervention = maintenanceInterventionRepository.findById(id);
        if (!maintenanceIntervention.isPresent()) {
            throw new EntityNotFoundException("MaintenanceIntervention not found");
        }
        return maintenanceInterventionMapper.toDto(maintenanceIntervention.get());
    }

    public MaintenanceInterventionDTO update(MaintenanceInterventionDTO maintenanceInterventionDTO) {
        Optional<MaintenanceIntervention> maintenanceIntervention = maintenanceInterventionRepository.findById(maintenanceInterventionDTO.getId());
        if (!maintenanceIntervention.isPresent()) {
            throw new EntityNotFoundException("MaintenanceIntervention not found");
        }
        MaintenanceIntervention maintenanceInterventionToUpdate = maintenanceInterventionMapper.toEntity(maintenanceInterventionDTO);
        return maintenanceInterventionMapper.toDto(maintenanceInterventionRepository.save(maintenanceInterventionToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<MaintenanceIntervention> maintenanceIntervention = maintenanceInterventionRepository.findById(id);
        if (!maintenanceIntervention.isPresent()) {
            throw new EntityNotFoundException("MaintenanceIntervention not found");
        }
        maintenanceInterventionRepository.delete(maintenanceIntervention.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<MaintenanceInterventionDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<MaintenanceIntervention> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<MaintenanceIntervention> page = maintenanceInterventionRepository.findAll(spec, pageable);
        return page.map(maintenanceInterventionMapper::toDto);
    }
}
