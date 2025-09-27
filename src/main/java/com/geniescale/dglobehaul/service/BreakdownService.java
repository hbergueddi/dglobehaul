package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.BreakdownMapper;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.repository.BreakdownRepository;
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
public class BreakdownService {
    private final BreakdownRepository breakdownRepository;
    private final BreakdownMapper breakdownMapper;

    public BreakdownService(BreakdownRepository breakdownRepository, BreakdownMapper breakdownMapper) {
        this.breakdownMapper = breakdownMapper;
        this.breakdownRepository = breakdownRepository;
    }

    public BreakdownDTO save(BreakdownDTO breakdownDTO) {
        Breakdown breakdown = breakdownRepository.save(breakdownMapper.toEntity(breakdownDTO));
        return breakdownMapper.toDto(breakdown);
    }

    public BreakdownDTO findById(Integer id) {
        Optional<Breakdown> breakdown = breakdownRepository.findById(id);
        if (!breakdown.isPresent()) {
            throw new EntityNotFoundException("Breakdown not found");
        }
        return breakdownMapper.toDto(breakdown.get());
    }

    public BreakdownDTO update(BreakdownDTO breakdownDTO) {
        Optional<Breakdown> breakdown = breakdownRepository.findById(breakdownDTO.getId());
        if (!breakdown.isPresent()) {
            throw new EntityNotFoundException("Breakdown not found");
        }
        Breakdown breakdownToUpdate = breakdownMapper.toEntity(breakdownDTO);
        return breakdownMapper.toDto(breakdownRepository.save(breakdownToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<Breakdown> breakdown = breakdownRepository.findById(id);
        if (!breakdown.isPresent()) {
            throw new EntityNotFoundException("Breakdown not found");
        }
        breakdownRepository.delete(breakdown.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<BreakdownDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Breakdown> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Breakdown> page = breakdownRepository.findAll(spec, pageable);
        return page.map(breakdownMapper::toDto);
    }

    public List<BreakdownDTO> findAll() {
        return breakdownMapper.toDtos(breakdownRepository.findAll());
    }
}
