package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.VehicleTypeDTO;
import com.geniescale.dglobehaul.model.VehicleType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehicleTypeMapper {
    VehicleTypeDTO toDTO(VehicleType entity);

    VehicleType toEntity(VehicleTypeDTO dto);

    List<VehicleTypeDTO> toDTOList(List<VehicleType> entities);
}
