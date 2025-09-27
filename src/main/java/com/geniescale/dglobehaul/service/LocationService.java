package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.LocationDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.LocationMapper;
import com.geniescale.dglobehaul.model.Location;
import com.geniescale.dglobehaul.repository.LocationRepository;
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
public class LocationService {
    private final LocationRepository locationRepository;
    private final LocationMapper locationMapper;

    public LocationService(LocationRepository locationRepository, LocationMapper locationMapper) {
        this.locationMapper = locationMapper;
        this.locationRepository = locationRepository;
    }

    public LocationDTO save(LocationDTO locationDTO) {
        Location location = locationRepository.save(locationMapper.toEntity(locationDTO));
        return locationMapper.toDto(location);
    }

    public LocationDTO findById(Integer id) {
        Optional<Location> location = locationRepository.findById(id);
        if (!location.isPresent()) {
            throw new EntityNotFoundException("Location not found");
        }
        return locationMapper.toDto(location.get());
    }

    public LocationDTO update(LocationDTO locationDTO) {
        Optional<Location> location = locationRepository.findById(locationDTO.getId());
        if (!location.isPresent()) {
            throw new EntityNotFoundException("Location not found");
        }
        Location locationToUpdate = locationMapper.toEntity(locationDTO);
        return locationMapper.toDto(locationRepository.save(locationToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Location> location = locationRepository.findById(id);
        if (!location.isPresent()) {
            throw new EntityNotFoundException("Location not found");
        }
        locationRepository.delete(location.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<LocationDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Location> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Location> page = locationRepository.findAll(spec, pageable);
        return page.map(locationMapper::toDto);
    }

    public List<LocationDTO> findAll() {
        return locationMapper.toDtos(locationRepository.findAll());
    }
}
