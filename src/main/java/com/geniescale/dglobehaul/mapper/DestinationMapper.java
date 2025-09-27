package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.DestinationDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.model.Destination;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {LocationMapper.class, RouteTypeMapper.class})
public interface DestinationMapper {
    DestinationDTO toDto(Destination entity);
    Destination toEntity(DestinationDTO dto);

    List<DestinationDTO> toDtos(List<Destination> entities);
}
