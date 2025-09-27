package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.MaintenancePlanDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.MaintenancePanMapper;
import com.geniescale.dglobehaul.model.MaintenancePlan;
import com.geniescale.dglobehaul.repository.MaintenancePlanRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Service
public class MaintenancePlanService {
    private final MaintenancePlanRepository maintenancePlanRepository;
    private final MaintenancePanMapper maintenancePanMapper;

  public MaintenancePlanService(MaintenancePlanRepository maintenancePlanRepository, MaintenancePanMapper maintenancePanMapper) {
      this.maintenancePlanRepository = maintenancePlanRepository;
      this.maintenancePanMapper = maintenancePanMapper;
  }


    public MaintenancePlanDTO save(MaintenancePlanDTO maintenancePlanDTO) {
        MaintenancePlan maintenancePlan = maintenancePlanRepository.save(maintenancePanMapper.toEntity(maintenancePlanDTO));
        return maintenancePanMapper.toDto(maintenancePlan);
    }

    public MaintenancePlanDTO findById(Integer id) {
        Optional<MaintenancePlan> maintenancePlan = maintenancePlanRepository.findById(id);
        if (!maintenancePlan.isPresent()) {
            throw new EntityNotFoundException("MaintenancePlan not found");
        }
        return maintenancePanMapper.toDto(maintenancePlan.get());
    }

    public MaintenancePlanDTO update(MaintenancePlanDTO maintenancePlanDTO) {
        Optional<MaintenancePlan> maintenancePlan = maintenancePlanRepository.findById(maintenancePlanDTO.getId());
        if (!maintenancePlan.isPresent()) {
            throw new EntityNotFoundException("MaintenancePlan not found");
        }
        MaintenancePlan maintenancePlanToUpdate = maintenancePanMapper.toEntity(maintenancePlanDTO);
        return maintenancePanMapper.toDto(maintenancePlanRepository.save(maintenancePlanToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<MaintenancePlan> maintenancePlan = maintenancePlanRepository.findById(id);
        if (!maintenancePlan.isPresent()) {
            throw new EntityNotFoundException("MaintenancePlan not found");
        }
        maintenancePlanRepository.delete(maintenancePlan.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<MaintenancePlanDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<MaintenancePlan> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<MaintenancePlan> page = maintenancePlanRepository.findAll(spec, pageable);
        return page.map(maintenancePanMapper::toDto);
    }
}
