package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.ContactPersonDTO;
import com.geniescale.dglobehaul.model.ContactPerson;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ContactPersonMapper {
    ContactPersonDTO toDto(ContactPerson entity);
    ContactPerson toEntity(ContactPersonDTO dto);
}
