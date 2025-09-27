package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.Util.Messages;
import com.geniescale.dglobehaul.dto.VehicleMileageLogDTO;
import com.geniescale.dglobehaul.dto.ResponseMessage;
import com.geniescale.dglobehaul.mapper.VehicleMileageLogMapper;
import com.geniescale.dglobehaul.model.VehicleMileageLog;
import com.geniescale.dglobehaul.repository.VehicleMileageLogRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Service
public class VehicleMileageLogService {
    private final VehicleMileageLogRepository vehicleMileageLogRepository;
    private final VehicleMileageLogMapper vehicleMileageLogMapper;

    public VehicleMileageLogService(VehicleMileageLogRepository vehicleMileageLogRepository, VehicleMileageLogMapper vehicleMileageLogMapper) {
        this.vehicleMileageLogMapper = vehicleMileageLogMapper;
        this.vehicleMileageLogRepository = vehicleMileageLogRepository;
    }

    public VehicleMileageLogDTO save(VehicleMileageLogDTO vehicleMileageLogDTO) {
        VehicleMileageLog vehicleMileageLog = vehicleMileageLogRepository.save(vehicleMileageLogMapper.toEntity(vehicleMileageLogDTO));
        return vehicleMileageLogMapper.toDto(vehicleMileageLog);
    }

    public VehicleMileageLogDTO findById(Integer id) {
        Optional<VehicleMileageLog> vehicleMileageLog = vehicleMileageLogRepository.findById(id);
        if (!vehicleMileageLog.isPresent()) {
            throw new EntityNotFoundException("VehicleMileageLog not found");
        }
        return vehicleMileageLogMapper.toDto(vehicleMileageLog.get());
    }

    public VehicleMileageLogDTO update(VehicleMileageLogDTO vehicleMileageLogDTO) {
        Optional<VehicleMileageLog> vehicleMileageLog = vehicleMileageLogRepository.findById(vehicleMileageLogDTO.getId());
        if (!vehicleMileageLog.isPresent()) {
            throw new EntityNotFoundException("VehicleMileageLog not found");
        }
        VehicleMileageLog vehicleMileageLogToUpdate = vehicleMileageLogMapper.toEntity(vehicleMileageLogDTO);
        return vehicleMileageLogMapper.toDto(vehicleMileageLogRepository.save(vehicleMileageLogToUpdate));
    }

    public ResponseMessage delete(Integer id) {
        Optional<VehicleMileageLog> vehicleMileageLog = vehicleMileageLogRepository.findById(id);
        if (!vehicleMileageLog.isPresent()) {
            throw new EntityNotFoundException("vehicleMileageLog not found");
        }
        vehicleMileageLogRepository.delete(vehicleMileageLog.get());
        return new ResponseMessage(200,  LocalDateTime.now(), Messages.DELETE_SUCCESS);
    }
    public Page<VehicleMileageLogDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<VehicleMileageLog> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<VehicleMileageLog> page = vehicleMileageLogRepository.findAll(spec, pageable);
        return page.map(vehicleMileageLogMapper::toDto);
    }
}
