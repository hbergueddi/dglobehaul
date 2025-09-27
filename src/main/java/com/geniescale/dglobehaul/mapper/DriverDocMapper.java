package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.DriverDocDTO;
import com.geniescale.dglobehaul.model.DriverDoc;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {DriverMapper.class, DocTypeMapper.class})
public interface DriverDocMapper {

    @Mapping(target = "docTypeDTO", source = "docType")
    DriverDocDTO toDto(DriverDoc entity);

    DriverDoc toEntity(DriverDocDTO dto);

    List<DriverDocDTO> toDtos(List<DriverDoc> entities);
}

