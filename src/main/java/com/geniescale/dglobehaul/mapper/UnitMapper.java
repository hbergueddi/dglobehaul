package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.DocTypeDTO;
import com.geniescale.dglobehaul.dto.UnitDTO;
import com.geniescale.dglobehaul.model.DocType;
import com.geniescale.dglobehaul.model.Unit;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UnitMapper {
    UnitDTO toDto(Unit entity);
    Unit toEntity(UnitDTO dto);
    List<UnitDTO> toDtos(List<Unit> entities);

}
