package com.geniescale.dglobehaul.dto;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StatusDTO {
    private Integer id;
    private String label;
    private Integer category;
    private String description;
    private String color;
}
