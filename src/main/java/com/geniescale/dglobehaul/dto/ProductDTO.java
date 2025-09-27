package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Unit;

import lombok.*;
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private Integer id;
    private String label;
    private String reference;
    private UnitDTO unit;
}
