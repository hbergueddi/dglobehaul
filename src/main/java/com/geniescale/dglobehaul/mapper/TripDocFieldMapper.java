package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.TripDocFieldDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.model.TripDocField;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {DocTypeMapper.class})
public interface TripDocFieldMapper {
    TripDocFieldDTO toDto(TripDocField entity);
    TripDocField toEntity(TripDocFieldDTO dto);

    List<TripDocFieldDTO> toDtos(List<TripDocField> entities);
}
