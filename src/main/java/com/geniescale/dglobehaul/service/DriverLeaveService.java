package com.geniescale.dglobehaul.service;

import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.DriverLeaveDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.DriverLeaveMapper;
import com.geniescale.dglobehaul.model.Driver;
import com.geniescale.dglobehaul.model.DriverLeave;
import com.geniescale.dglobehaul.repository.DriverLeaveRepository;
import com.geniescale.dglobehaul.repository.DriverRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class DriverLeaveService {

    private final DriverLeaveRepository driverLeaveRepository;
    private final DriverRepository driverRepository;
    private final DriverLeaveMapper driverLeaveMapper;

    public DriverLeaveService(DriverLeaveRepository driverLeaveRepository, DriverRepository driverRepository, DriverLeaveMapper driverLeaveMapper) {
        this.driverLeaveRepository = driverLeaveRepository;
        this.driverRepository = driverRepository;
        this.driverLeaveMapper = driverLeaveMapper;
    }

    @Transactional
    public DriverLeaveDTO save(DriverLeaveDTO dto) {
        DriverLeave leave = driverLeaveMapper.toEntity(dto);
        DriverLeave saved = driverLeaveRepository.save(leave);
        return driverLeaveMapper.toDto(saved);
    }

    @Transactional
    public DriverLeaveDTO update(DriverLeaveDTO dto) {
        Optional<DriverLeave> existing = driverLeaveRepository.findById(dto.getId());
        if (!existing.isPresent()) {
            throw new EntityNotFoundException("Data not found");
        }
        DriverLeave leave = driverLeaveMapper.toEntity(dto);
        DriverLeave updated = driverLeaveRepository.save(leave);
        return driverLeaveMapper.toDto(updated);
    }

    @Transactional
    public ResponseMessage delete(Integer id) {
        Optional<DriverLeave> existing = driverLeaveRepository.findById(id);
        if (!existing.isPresent()) {
            throw new EntityNotFoundException("Data not found");
        }
        driverLeaveRepository.deleteById(id);
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }

    @Transactional(readOnly = true)
    public DriverLeaveDTO getById(Integer id) {
        Optional<DriverLeave> driverLeave = driverLeaveRepository.findById(id);
        if (!driverLeave.isPresent()) {
            throw new EntityNotFoundException("Data not found");
        }
        return driverLeaveMapper.toDto(driverLeave.get());
    }

    @Transactional(readOnly = true)
    public Page<DriverLeaveDTO> findAll(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<DriverLeave> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<DriverLeave> page = driverLeaveRepository.findAll(spec, pageable);
        return driverLeaveRepository.findAll(pageable).map(driverLeaveMapper::toDto);
    }

    public List<DriverLeaveDTO> findAll() {
        return driverLeaveMapper.toDtos(driverLeaveRepository.findAll());
    }
}

