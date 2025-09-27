package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.RouteTypeDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.RouteTypeMapper;
import com.geniescale.dglobehaul.model.RouteType;
import com.geniescale.dglobehaul.repository.RouteTypeRepository;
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
public class RouteTypeService {
    private final RouteTypeRepository routeTypeRepository;
    private final RouteTypeMapper routeTypeMapper;

    public RouteTypeService(RouteTypeRepository routeTypeRepository, RouteTypeMapper routeTypeMapper) {
        this.routeTypeMapper = routeTypeMapper;
        this.routeTypeRepository = routeTypeRepository;
    }

    public RouteTypeDTO save(RouteTypeDTO routeTypeDTO) {
        RouteType RouteType = routeTypeRepository.save(routeTypeMapper.toEntity(routeTypeDTO));
        return routeTypeMapper.toDto(RouteType);
    }

    public RouteTypeDTO findById(Integer id) {
        Optional<RouteType> routeType = routeTypeRepository.findById(id);
        if (!routeType.isPresent()) {
            throw new EntityNotFoundException("RouteType not found");
        }
        return routeTypeMapper.toDto(routeType.get());
    }

    public RouteTypeDTO update(RouteTypeDTO routeTypeDTO) {
        Optional<RouteType> routeType = routeTypeRepository.findById(routeTypeDTO.getId());
        if (!routeType.isPresent()) {
            throw new EntityNotFoundException("RouteType not found");
        }
        RouteType routeTypeToUpdate = routeTypeMapper.toEntity(routeTypeDTO);
        return routeTypeMapper.toDto(routeTypeRepository.save(routeTypeToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<RouteType> routeType = routeTypeRepository.findById(id);
        if (!routeType.isPresent()) {
            throw new EntityNotFoundException("RouteType not found");
        }
        routeTypeRepository.delete(routeType.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<RouteTypeDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<RouteType> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<RouteType> page = routeTypeRepository.findAll(spec, pageable);
        return page.map(routeTypeMapper::toDto);
    }

    public List<RouteTypeDTO> findAll() {
        return routeTypeMapper.toDtos(routeTypeRepository.findAll());
    }
}
