package com.geniescale.dglobehaul.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class TripSegment extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @PastOrPresent
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime departureTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime arrivalTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime plannedDepartureTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime plannedArrivalTime;

    @Column(nullable = false)
    @NotNull
    private Boolean express;

    @OneToMany(mappedBy = "tripSegment", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cargo> cargos;

    @ManyToOne(optional = false)
    @JoinColumn( nullable = false)
    @NotNull
    private Trip trip;

    @ManyToOne(optional = false)
    @JoinColumn( nullable = false)
    @NotNull
    private Destination destination;

    @ManyToOne(optional = false)
    @JoinColumn(name = "primary_driver_id", nullable = false)
    @NotNull
    private Driver primaryDriver;

    @ManyToOne
    @JoinColumn(name = "secondary_driver_id")
    private Driver secondaryDriver;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private RouteType routeType;

    @ManyToOne(optional=false)
    @JoinColumn(nullable = false)
    @NotNull
    private Client client;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Status status;

    @OneToMany(mappedBy = "tripSegment", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TripDocument> tripDocuments;


}
