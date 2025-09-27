package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.DestinationDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.DestinationMapper;
import com.geniescale.dglobehaul.model.Destination;
import com.geniescale.dglobehaul.repository.DestinationRepository;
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
public class DestinationService {
    private final DestinationRepository destinationRepository;
    private final DestinationMapper destinationMapper;

    public DestinationService(DestinationRepository destinationRepository, DestinationMapper destinationMapper) {
        this.destinationMapper = destinationMapper;
        this.destinationRepository = destinationRepository;
    }

    public DestinationDTO save(DestinationDTO destinationDTO) {
        Destination destination = destinationRepository.save(destinationMapper.toEntity(destinationDTO));
        return destinationMapper.toDto(destination);
    }

    public DestinationDTO findById(Integer id) {
        Optional<Destination> destination = destinationRepository.findById(id);
        if (!destination.isPresent()) {
            throw new EntityNotFoundException("Destination not found");
        }
        return destinationMapper.toDto(destination.get());
    }

    public DestinationDTO update(DestinationDTO destinationDTO) {
        Optional<Destination> destination = destinationRepository.findById(destinationDTO.getId());
        if (!destination.isPresent()) {
            throw new EntityNotFoundException("Destination not found");
        }
        Destination destinationToUpdate = destinationMapper.toEntity(destinationDTO);
        return destinationMapper.toDto(destinationRepository.save(destinationToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Destination> destination = destinationRepository.findById(id);
        if (!destination.isPresent()) {
            throw new EntityNotFoundException("Destination not found");
        }
        destinationRepository.delete(destination.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<DestinationDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Destination> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Destination> page = destinationRepository.findAll(spec, pageable);
        return page.map(destinationMapper::toDto);
    }

    public List<DestinationDTO> findAll() {
        return destinationMapper.toDtos(destinationRepository.findAll());
    }
}
