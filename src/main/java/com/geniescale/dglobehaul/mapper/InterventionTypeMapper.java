package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.InterventionTypeDTO;
import com.geniescale.dglobehaul.model.InterventionType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InterventionTypeMapper {
    InterventionTypeDTO toDto(InterventionType entity);
    InterventionType toEntity(InterventionTypeDTO dto);
    List<InterventionTypeDTO> toDtos(List<InterventionType> entities);
}
