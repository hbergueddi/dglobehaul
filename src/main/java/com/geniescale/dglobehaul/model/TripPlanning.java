package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class TripPlanning extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    private Destination destination;

    @ManyToOne(optional = false)
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    private Driver primaryDriver;

    @ManyToOne
    private Driver secondaryDriver;

    @ManyToOne(optional = false)
    private RouteType tripType;


    private LocalDateTime plannedDepartureTime;

    private LocalDateTime plannedArrivalTime;

    @ManyToOne
    private PlanningStatus planningStatus;

    @OneToMany(mappedBy = "tripPlanning")
    private List<Cargo> cargos;

    private String comments;
}
