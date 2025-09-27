package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.VehicleDocDTO;
import com.geniescale.dglobehaul.model.VehicleDoc;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {DocTypeMapper.class, VehicleMapper.class})
public interface VehicleDocMapper {
    @Mapping(target = "docTypeDTO", source = "docType")
    VehicleDocDTO toDTO(VehicleDoc entity);

    VehicleDoc toEntity(VehicleDocDTO dto);

    List<VehicleDocDTO> toDTOList(List<VehicleDoc> entities);
}
