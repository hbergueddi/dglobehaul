package com.geniescale.dglobehaul.dto;

import com.geniescale.dglobehaul.model.Driver;
import com.geniescale.dglobehaul.model.FuelStation;
import com.geniescale.dglobehaul.model.Trip;
import com.geniescale.dglobehaul.model.Vehicle;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FuelConsumptionDTO {
    private Integer id;
    private LocalDateTime refuelDate;
    private double quantityLiters;
    private double pricePerLiter;
    private double totalCost;
    private String url;
    private TripDTO trip;
    private VehicleDTO vehicle;
    private DriverDTO driver;
    private FuelStationDTO fuelStation;




}
