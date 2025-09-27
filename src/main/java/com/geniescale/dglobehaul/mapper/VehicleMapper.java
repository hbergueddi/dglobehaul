package com.geniescale.dglobehaul.mapper;


import com.geniescale.dglobehaul.dto.VehicleDTO;
import com.geniescale.dglobehaul.model.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {StatusMapper.class, VehicleDocMapper.class, VehicleTypeMapper.class})
public interface VehicleMapper {

    @Mapping(target = "statusDTO", source = "status")
    @Mapping(target = "vehicleTypeDTO", source = "vehicleType")
    VehicleDTO toDTO(Vehicle entity);


    @Mapping(target = "status", source = "statusDTO")
    @Mapping(target = "vehicleType", source = "vehicleTypeDTO")
    Vehicle toEntity(VehicleDTO dto);

    List<VehicleDTO> toDTOs(List<Vehicle> entities);

    List<Vehicle> toEntities(List<VehicleDTO> dtos);
}
