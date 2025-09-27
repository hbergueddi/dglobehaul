package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.CurrencyDTO;
import com.geniescale.dglobehaul.dto.LocationDTO;
import com.geniescale.dglobehaul.model.Currency;
import com.geniescale.dglobehaul.model.Location;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LocationMapper {
    LocationDTO toDto(Location entity);
    Location toEntity(LocationDTO dto);
    List<LocationDTO> toDtos(List<Location> entities);
}
