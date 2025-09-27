package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.TripDocumentDTO;
import com.geniescale.dglobehaul.model.TripDocument;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {DocTypeMapper.class, TripDocFieldMapper.class, TripSegmentMapper.class})
public interface TripDocumentMapper {
    TripDocumentDTO toDto(TripDocument entity);
    TripDocument toEntity(TripDocumentDTO dto);

    List<TripDocumentDTO> toDtos(List<TripDocument> entities);
}
