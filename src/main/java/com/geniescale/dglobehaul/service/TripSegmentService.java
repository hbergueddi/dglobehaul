package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.dto.TripSegmentDTO;
import com.geniescale.dglobehaul.mapper.TripSegmentMapper;
import com.geniescale.dglobehaul.model.TripSegment;
import com.geniescale.dglobehaul.repository.TripSegmentRepository;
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
public class TripSegmentService {
    private final TripSegmentRepository tripSegmentRepository;
    private final TripSegmentMapper tripSegmentMapper;

    public TripSegmentService(TripSegmentRepository tripSegmentRepository, TripSegmentMapper tripSegmentMapper) {
        this.tripSegmentMapper = tripSegmentMapper;
        this.tripSegmentRepository = tripSegmentRepository;
    }

    public TripSegmentDTO save(TripSegmentDTO tripSegmentDTO) {
        TripSegment tripSegment = tripSegmentRepository.save(tripSegmentMapper.toEntity(tripSegmentDTO));
        return tripSegmentMapper.toDto(tripSegment);
    }

    public TripSegmentDTO findById(Integer id) {
        Optional<TripSegment> tripSegment = tripSegmentRepository.findById(id);
        if (!tripSegment.isPresent()) {
            throw new EntityNotFoundException("TripSegment not found");
        }
        return tripSegmentMapper.toDto(tripSegment.get());
    }

    public TripSegmentDTO update(TripSegmentDTO tripSegmentDTO) {
        Optional<TripSegment> TripSegment = tripSegmentRepository.findById(tripSegmentDTO.getId());
        if (!TripSegment.isPresent()) {
            throw new EntityNotFoundException("TripSegment not found");
        }
        TripSegment tripSegmentToUpdate = tripSegmentMapper.toEntity(tripSegmentDTO);
        return tripSegmentMapper.toDto(tripSegmentRepository.save(tripSegmentToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<TripSegment> tripSegment = tripSegmentRepository.findById(id);
        if (!tripSegment.isPresent()) {
            throw new EntityNotFoundException("TripSegment not found");
        }
        tripSegmentRepository.delete(tripSegment.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<TripSegmentDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<TripSegment> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<TripSegment> page = tripSegmentRepository.findAll(spec, pageable);
        return page.map(tripSegmentMapper::toDto);
    }

    public List<TripSegmentDTO> findAll() {
        return tripSegmentMapper.toDtos(tripSegmentRepository.findAll());
    }
}
