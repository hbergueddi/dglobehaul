package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.InterventionTypeDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.InterventionTypeMapper;
import com.geniescale.dglobehaul.model.InterventionType;
import com.geniescale.dglobehaul.repository.InterventionTypeRepository;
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
public class InterventionTypeService {
    private final InterventionTypeRepository interventionTypeRepository;
    private final InterventionTypeMapper interventionTypeMapper;

    public InterventionTypeService(InterventionTypeRepository interventionTypeRepository, InterventionTypeMapper interventionTypeMapper) {
        this.interventionTypeMapper = interventionTypeMapper;
        this.interventionTypeRepository = interventionTypeRepository;
    }

    public InterventionTypeDTO save(InterventionTypeDTO interventionTypeDTO) {
        InterventionType interventionType = interventionTypeRepository.save(interventionTypeMapper.toEntity(interventionTypeDTO));
        return interventionTypeMapper.toDto(interventionType);
    }

    public InterventionTypeDTO findById(Integer id) {
        Optional<InterventionType> interventionType = interventionTypeRepository.findById(id);
        if (!interventionType.isPresent()) {
            throw new EntityNotFoundException("InterventionType not found");
        }
        return interventionTypeMapper.toDto(interventionType.get());
    }

    public InterventionTypeDTO update(InterventionTypeDTO interventionTypeDTO) {
        Optional<InterventionType> interventionType = interventionTypeRepository.findById(interventionTypeDTO.getId());
        if (!interventionType.isPresent()) {
            throw new EntityNotFoundException("InterventionType not found");
        }
        InterventionType interventionTypeToUpdate = interventionTypeMapper.toEntity(interventionTypeDTO);
        return interventionTypeMapper.toDto(interventionTypeRepository.save(interventionTypeToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<InterventionType> interventionType = interventionTypeRepository.findById(id);
        if (!interventionType.isPresent()) {
            throw new EntityNotFoundException("InterventionType not found");
        }
        interventionTypeRepository.delete(interventionType.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<InterventionTypeDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<InterventionType> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<InterventionType> page = interventionTypeRepository.findAll(spec, pageable);
        return page.map(interventionTypeMapper::toDto);
    }

    public List<InterventionTypeDTO> findAll() {
        return interventionTypeMapper.toDtos(interventionTypeRepository.findAll());
    }
}
