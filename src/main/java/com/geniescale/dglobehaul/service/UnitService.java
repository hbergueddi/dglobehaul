package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.UnitDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.UnitMapper;
import com.geniescale.dglobehaul.model.Unit;
import com.geniescale.dglobehaul.repository.UnitRepository;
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
public class UnitService {
    private final UnitRepository unitRepository;
    private final UnitMapper unitMapper;

    public UnitService(UnitRepository unitRepository, UnitMapper unitMapper) {
        this.unitMapper = unitMapper;
        this.unitRepository = unitRepository;
    }

    public UnitDTO save(UnitDTO unitDTO) {
        Unit unit = unitRepository.save(unitMapper.toEntity(unitDTO));
        return unitMapper.toDto(unit);
    }

    public UnitDTO findById(Integer id) {
        Optional<Unit> unit = unitRepository.findById(id);
        if (!unit.isPresent()) {
            throw new EntityNotFoundException("Unit not found");
        }
        return unitMapper.toDto(unit.get());
    }

    public UnitDTO update(UnitDTO unitDTO) {
        Optional<Unit> unit = unitRepository.findById(unitDTO.getId());
        if (!unit.isPresent()) {
            throw new EntityNotFoundException("Unit not found");
        }
        Unit unitToUpdate = unitMapper.toEntity(unitDTO);
        return unitMapper.toDto(unitRepository.save(unitToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Unit> unit = unitRepository.findById(id);
        if (!unit.isPresent()) {
            throw new EntityNotFoundException("Unit not found");
        }
        unitRepository.delete(unit.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<UnitDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Unit> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Unit> page = unitRepository.findAll(spec, pageable);
        return page.map(unitMapper::toDto);
    }

    public List<UnitDTO> findAll() {
        return unitMapper.toDtos(unitRepository.findAll());
    }
}
