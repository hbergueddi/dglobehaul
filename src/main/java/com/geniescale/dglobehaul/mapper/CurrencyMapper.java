package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.CurrencyDTO;
import com.geniescale.dglobehaul.dto.DocTypeDTO;
import com.geniescale.dglobehaul.model.Currency;
import com.geniescale.dglobehaul.model.DocType;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CurrencyMapper {
    CurrencyDTO toDto(Currency entity);
    Currency toEntity(CurrencyDTO dto);
    List<CurrencyDTO> toDtos(List<Currency> entities);
}
