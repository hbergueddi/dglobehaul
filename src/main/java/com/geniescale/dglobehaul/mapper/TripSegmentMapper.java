package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.TripSegmentDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.model.TripSegment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VehicleMapper.class, DriverMapper.class, StatusMapper.class, TripMapper.class, DestinationMapper.class,RouteTypeMapper.class,TripDocumentMapper.class, ClientMapper.class})
public interface TripSegmentMapper {

   // @Mapping(target = "trip", ignore = true)
    TripSegmentDTO toDto(TripSegment entity);

    //  @Mapping(target = "trip", ignore = true)
    TripSegment toEntity(TripSegmentDTO dto);

    List<TripSegmentDTO> toDtos(List<TripSegment> entities);
}
