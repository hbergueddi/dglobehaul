package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.DocTypeDTO;
import com.geniescale.dglobehaul.model.DocType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DocTypeMapper {
    DocTypeDTO toDto(DocType entity);
    DocType toEntity(DocTypeDTO dto);

    List<DocTypeDTO> toDtos(List<DocType> entities);
}
