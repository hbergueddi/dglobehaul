package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.BreakdownDTO;
import com.geniescale.dglobehaul.dto.CargoDTO;
import com.geniescale.dglobehaul.model.Breakdown;
import com.geniescale.dglobehaul.model.Cargo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProductMapper.class, TripSegmentMapper.class})
public interface CargoMapper {


    //@Mapping(target = "tripSegment", ignore = true)
    CargoDTO toDto(Cargo entity);

  //  @Mapping(target = "tripSegment", ignore = true)
    Cargo toEntity(CargoDTO dto);

    List<CargoDTO> toDtos(List<Cargo> entities);
}
