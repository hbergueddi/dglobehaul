package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Vehicle;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VehicleMileageLogDTO {

    private Integer id;
    private LocalDate date;
    private Integer mileageKm;
    private VehicleDTO vehicle;
}
