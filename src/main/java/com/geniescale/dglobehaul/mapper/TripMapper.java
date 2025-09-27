package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.TripDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.model.Trip;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VehicleMapper.class, DriverMapper.class, StatusMapper.class})
public interface TripMapper {
    @Mapping(target = "tripSegments", source = "tripSegments")
    TripDTO toDto(Trip entity);
    @Mapping(target = "tripSegments", source = "tripSegments")
    Trip toEntity(TripDTO dto);

    List<TripDTO> toDtos(List<Trip> entities);
}
