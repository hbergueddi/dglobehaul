package com.geniescale.dglobehaul.mapper;

import com.geniescale.dglobehaul.dto.ClientDTO;
import com.geniescale.dglobehaul.dto.ProductDTO;
import com.geniescale.dglobehaul.model.Client;
import com.geniescale.dglobehaul.model.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {UnitMapper.class})
public interface ProductMapper {
    ProductDTO toDto(Product entity);
    Product toEntity(ProductDTO dto);

    List<ProductDTO> toDtos(List<Product> entities);
}
