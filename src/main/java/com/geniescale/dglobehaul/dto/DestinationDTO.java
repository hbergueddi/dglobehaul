package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Location;
import com.geniescale.dglobehaul.model.RouteType;
import com.geniescale.dglobehaul.model.TripSegment;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DestinationDTO {
    private Integer id;
    private String label;
    private String description;
    private String departurePort;
    private String arrivalPort;
    private Double distanceKm;
    private Integer estimatedDurationDays;
    private Boolean active;
    private LocationDTO departure;
    private LocationDTO arrival;
    private RouteTypeDTO routeType;
}
