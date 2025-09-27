package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.TripDocFieldDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.TripDocFieldMapper;
import com.geniescale.dglobehaul.model.TripDocField;
import com.geniescale.dglobehaul.repository.TripDocFieldRepository;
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
public class TripDocFieldService {
    private final TripDocFieldRepository tripDocFieldRepository;
    private final TripDocFieldMapper tripDocFieldMapper;

    public TripDocFieldService(TripDocFieldRepository tripDocFieldRepository, TripDocFieldMapper tripDocFieldMapper) {
        this.tripDocFieldMapper = tripDocFieldMapper;
        this.tripDocFieldRepository = tripDocFieldRepository;
    }

    public TripDocFieldDTO save(TripDocFieldDTO tripDocFieldDTO) {
        TripDocField tripDocField = tripDocFieldRepository.save(tripDocFieldMapper.toEntity(tripDocFieldDTO));
        return tripDocFieldMapper.toDto(tripDocField);
    }

    public TripDocFieldDTO findById(Integer id) {
        Optional<TripDocField> tripDocField = tripDocFieldRepository.findById(id);
        if (!tripDocField.isPresent()) {
            throw new EntityNotFoundException("TripDocField not found");
        }
        return tripDocFieldMapper.toDto(tripDocField.get());
    }

    public TripDocFieldDTO update(TripDocFieldDTO tripDocFieldDTO) {
        Optional<TripDocField> tripDocField = tripDocFieldRepository.findById(tripDocFieldDTO.getId());
        if (!tripDocField.isPresent()) {
            throw new EntityNotFoundException("TripDocField not found");
        }
        TripDocField tripDocFieldToUpdate = tripDocFieldMapper.toEntity(tripDocFieldDTO);
        return tripDocFieldMapper.toDto(tripDocFieldRepository.save(tripDocFieldToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<TripDocField> tripDocField = tripDocFieldRepository.findById(id);
        if (!tripDocField.isPresent()) {
            throw new EntityNotFoundException("TripDocField not found");
        }
        tripDocFieldRepository.delete(tripDocField.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<TripDocFieldDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<TripDocField> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<TripDocField> page = tripDocFieldRepository.findAll(spec, pageable);
        return page.map(tripDocFieldMapper::toDto);
    }

    public List<TripDocFieldDTO> findAll() {
        return tripDocFieldMapper.toDtos(tripDocFieldRepository.findAll());
    }
}
