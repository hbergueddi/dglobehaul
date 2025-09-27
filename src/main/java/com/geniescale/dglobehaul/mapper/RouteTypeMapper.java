package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.CurrencyDTO;
import com.geniescale.dglobehaul.dto.RouteTypeDTO;
import com.geniescale.dglobehaul.model.Currency;
import com.geniescale.dglobehaul.model.RouteType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RouteTypeMapper {
    RouteTypeDTO toDto(RouteType entity);
    RouteType toEntity(RouteTypeDTO dto);
    List<RouteTypeDTO> toDtos(List<RouteType> entities);
}
