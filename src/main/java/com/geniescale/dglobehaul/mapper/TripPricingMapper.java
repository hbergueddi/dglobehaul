package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.TripPricingDTO;
import com.geniescale.dglobehaul.model.TripPricing;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, DestinationMapper.class, CurrencyMapper.class})
public interface TripPricingMapper {
    TripPricingDTO toDto(TripPricing entity);
    TripPricing toEntity(TripPricingDTO dto);

    List<TripPricingDTO> toDtos(List<TripPricing> entities);
}
