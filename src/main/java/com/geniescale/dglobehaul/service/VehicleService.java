package com.geniescale.dglobehaul.service;


import com.geniescale.dglobehaul.Util.FilterParserUtil;
import com.geniescale.dglobehaul.dto.VehicleDTO;
import com.geniescale.dglobehaul.mapper.VehicleMapper;
import com.geniescale.dglobehaul.model.Driver;
import com.geniescale.dglobehaul.model.Vehicle;
import com.geniescale.dglobehaul.repository.VehicleRepository;
import com.geniescale.dglobehaul.specification.GenericSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class VehicleService {
    public VehicleRepository vehicleRepository;

    public final VehicleMapper vehicleMapper ;

    public VehicleService(VehicleRepository vehicleRepository, VehicleMapper vehicleMapper) {
        this.vehicleMapper = vehicleMapper;
        this.vehicleRepository = vehicleRepository;
    }

    public VehicleDTO save(VehicleDTO vehicleDTO)  {
        Vehicle vehicle = vehicleRepository.save(vehicleMapper.toEntity(vehicleDTO));
        return vehicleMapper.toDTO(vehicle);
    }
    public VehicleDTO update(VehicleDTO vehicleDTO) {

        Optional<Vehicle> optionalVehicle = vehicleRepository.findById(vehicleDTO.getId());
        if (!optionalVehicle.isPresent()) {
            throw new EntityNotFoundException("Vehicle not found");
        }
        Vehicle vehicleToUpdate = vehicleMapper.toEntity(vehicleDTO);
        return vehicleMapper.toDTO(vehicleRepository.save(vehicleToUpdate));
    }

    public void delete(Integer vehicleId) {
        Optional<Vehicle> vehicle = vehicleRepository.findById(vehicleId);
        if (!vehicle.isPresent()) {
            throw new EntityNotFoundException("Vehicle not found");
        }
        vehicleRepository.delete(vehicle.get());
    }
    public VehicleDTO getById(Integer vehicleId) {
        Optional<Vehicle> vehicle = vehicleRepository.findById(vehicleId);
        if (!vehicle.isPresent()) {
            throw new EntityNotFoundException("Vehicle not found");
        }
        return vehicleMapper.toDTO(vehicle.get());
    }
    public Page<VehicleDTO> findAllWithFilters(Map<String, String> filters, Pageable pageable) {
        GenericSpecification<Vehicle> spec = new GenericSpecification<>(FilterParserUtil.parseFilters(filters));
        Page<Vehicle> page = vehicleRepository.findAll(spec, pageable);
        return page.map(vehicleMapper::toDTO);
    }

    public List<VehicleDTO> findAll() {
        List<Vehicle> vehicles = vehicleRepository.findAll();
        return vehicleMapper.toDTOs(vehicles);
    }

    public List<VehicleDTO> findAllByVehicleTypeId(Integer id) {
        List<Vehicle> vehicles = vehicleRepository.findAllByVehicleTypeId(id);
        return vehicleMapper.toDTOs(vehicles);
    }
}
