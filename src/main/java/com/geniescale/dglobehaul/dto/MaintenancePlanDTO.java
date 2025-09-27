package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.InterventionType;
import com.geniescale.dglobehaul.model.Vehicle;
import lombok.*;
import java.time.LocalDate;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MaintenancePlanDTO {
    private Integer id;
    private Integer periodicityDays;
    private Integer periodicityKm;
    private LocalDate lastPerformedDate;
    private Integer lastMileagePerformed;
    private VehicleDTO vehicle;
    private InterventionTypeDTO interventionType;

}
