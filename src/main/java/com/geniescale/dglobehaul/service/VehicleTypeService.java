package com.geniescale.dglobehaul.service;

import com.geniescale.dglobehaul.dto.VehicleTypeDTO;
import com.geniescale.dglobehaul.mapper.VehicleTypeMapper;
import com.geniescale.dglobehaul.repository.VehicleTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleTypeService {

    private final VehicleTypeRepository vehicleTypeRepository;
    private final VehicleTypeMapper vehicleTypeMapper;

    public VehicleTypeService(VehicleTypeRepository vehicleTypeRepository, VehicleTypeMapper vehicleTypeMapper) {
        this.vehicleTypeRepository = vehicleTypeRepository;
        this.vehicleTypeMapper = vehicleTypeMapper;
    }

    public List<VehicleTypeDTO> findAll() {
        return vehicleTypeMapper.toDTOList(vehicleTypeRepository.findAll());
    }
}
