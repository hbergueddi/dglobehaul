package com.geniescale.dglobehaul.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.geniescale.dglobehaul.model.Product;
import com.geniescale.dglobehaul.model.TripPlanning;
import com.geniescale.dglobehaul.model.TripSegment;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class CargoDTO {
    private Integer id;
    private int quantity;
    private double weight;
    private ProductDTO product;
//    @JsonIgnoreProperties("cargos")
 //   private TripSegmentDTO tripSegment;

}
