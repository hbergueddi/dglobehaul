package com.geniescale.dglobehaul.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TripDocFieldDTO {
    private Integer id;
    private String label;
    private TripDocCategoryDTO tripDocCategory;

}
