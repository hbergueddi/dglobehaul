package com.geniescale.dglobehaul.dto;


import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MaintenanceInterventionDTO {

    private Integer id;
    private LocalDate interventionDate;
    private String description;
    private String technicianName;
    private Double cost;
    private Integer mileageAtIntervention;
    private String notes;
    private VehicleDTO vehicle;
    private InterventionTypeDTO interventionType;
    private BreakdownDTO breakdown;
}
