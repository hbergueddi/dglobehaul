package com.geniescale.dglobehaul.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LocationDTO {
    private Integer id;
    private String label;
    private String city;
    private String region;
    private String country;
    private String address;
    private Double latitude;
    private Double longitude;
}
