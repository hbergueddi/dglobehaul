package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.TripDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.TripMapper;
import com.geniescale.dglobehaul.mapper.TripSegmentMapper;
import com.geniescale.dglobehaul.model.Trip;
import com.geniescale.dglobehaul.model.TripSegment;
import com.geniescale.dglobehaul.repository.TripRepository;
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
public class TripService {
    private final TripRepository tripRepository;
    private final TripMapper tripMapper;

    private final TripSegmentMapper tripSegmentMapper;

    public TripService(TripRepository tripRepository, TripMapper tripMapper,TripSegmentMapper tripSegmentMapper) {
        this.tripMapper = tripMapper;
        this.tripRepository = tripRepository;
        this.tripSegmentMapper = tripSegmentMapper;
    }

    public TripDTO save(TripDTO tripDTO) {

        Trip trip = tripMapper.toEntity(tripDTO);

        if (trip.getTripSegments() != null) {
            trip.getTripSegments().forEach(segment -> {
                segment.setTrip(trip);
                if (segment.getCargos() != null) {
                    segment.getCargos().forEach(cargo -> cargo.setTripSegment(segment));
                }
            });
        }

        Trip savedTrip = tripRepository.save(trip);
        return tripMapper.toDto(savedTrip);
    }

    public TripDTO findById(Integer id) {
        Optional<Trip> trip = tripRepository.findById(id);
        if (!trip.isPresent()) {
            throw new EntityNotFoundException("Trip not found");
        }
        return tripMapper.toDto(trip.get());
    }

    public TripDTO update(TripDTO tripDTO) {
        Optional<Trip> tripOptional = tripRepository.findById(tripDTO.getId());
        if (!tripOptional.isPresent()) {
            throw new EntityNotFoundException("Trip not found");
        }
        tripDTO.setTripSegments(tripSegmentMapper.toDtos(tripOptional.get().getTripSegments()));
        return tripMapper.toDto(tripRepository.save(tripMapper.toEntity(tripDTO)));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Trip> trip = tripRepository.findById(id);
        if (!trip.isPresent()) {
            throw new EntityNotFoundException("Trip not found");
        }
        tripRepository.delete(trip.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<TripDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Trip> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Trip> page = tripRepository.findAll(spec, pageable);
        return page.map(tripMapper::toDto);
    }

    public List<TripDTO> findAll() {
        return tripMapper.toDtos(tripRepository.findAll());
    }
}
