package com.geniescale.dglobehaul.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.geniescale.dglobehaul.model.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TripSegmentDTO {

    private Integer id;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private LocalDateTime plannedDepartureTime;
    private LocalDateTime plannedArrivalTime;
    private Boolean express;
    private List<CargoDTO> cargos;
  //  @JsonIgnoreProperties("tripSegments")
  //  private TripDTO trip;
    private DestinationDTO destination;
    private DriverDTO primaryDriver;
    private DriverDTO secondaryDriver;
    private VehicleDTO vehicle;
    private ClientDTO client;
    private RouteTypeDTO routeType;
    private StatusDTO status;
}
