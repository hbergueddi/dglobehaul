package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.TripPricingDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.TripPricingMapper;
import com.geniescale.dglobehaul.model.TripPricing;
import com.geniescale.dglobehaul.repository.TripPricingRepository;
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
public class TripPricingService {
    private final TripPricingRepository tripPricingRepository;
    private final TripPricingMapper tripPricingMapper;

    public TripPricingService(TripPricingRepository tripPricingRepository, TripPricingMapper tripPricingMapper) {
        this.tripPricingMapper = tripPricingMapper;
        this.tripPricingRepository = tripPricingRepository;
    }

    public TripPricingDTO save(TripPricingDTO tripPricingDTO) {
        TripPricing tripPricing = tripPricingRepository.save(tripPricingMapper.toEntity(tripPricingDTO));
        return tripPricingMapper.toDto(tripPricing);
    }

    public TripPricingDTO findById(Integer id) {
        Optional<TripPricing> tripPricing = tripPricingRepository.findById(id);
        if (!tripPricing.isPresent()) {
            throw new EntityNotFoundException("TripPricing not found");
        }
        return tripPricingMapper.toDto(tripPricing.get());
    }

    public TripPricingDTO update(TripPricingDTO tripPricingDTO) {
        Optional<TripPricing> tripPricing = tripPricingRepository.findById(tripPricingDTO.getId());
        if (!tripPricing.isPresent()) {
            throw new EntityNotFoundException("TripPricing not found");
        }
        TripPricing tripPricingToUpdate = tripPricingMapper.toEntity(tripPricingDTO);
        return tripPricingMapper.toDto(tripPricingRepository.save(tripPricingToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<TripPricing> tripPricing = tripPricingRepository.findById(id);
        if (!tripPricing.isPresent()) {
            throw new EntityNotFoundException("TripPricing not found");
        }
        tripPricingRepository.delete(tripPricing.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<TripPricingDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<TripPricing> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<TripPricing> page = tripPricingRepository.findAll(spec, pageable);
        return page.map(tripPricingMapper::toDto);
    }

    public List<TripPricingDTO> findAll() {
        return tripPricingMapper.toDtos(tripPricingRepository.findAll());
    }
}
