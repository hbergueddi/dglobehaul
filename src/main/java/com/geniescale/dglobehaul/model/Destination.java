package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Destination extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(length = 50,nullable = false)
    @Size(min = 2, max = 50)
    @NotNull
    private String label;

    @Column(length = 50)
    @Size(min = 2, max = 50)
    private String description;

    @Column(length = 50)
    @Size(min = 2, max = 50)
    @NotNull
    private String departurePort;

    @Column(length = 50)
    @Size(min = 2, max = 50)
    @NotNull
    private String arrivalPort;

    @Column(nullable = false)
    @NotNull
    private Double distanceKm;

    @Column(nullable = false)
    @NotNull
    private Integer estimatedDurationDays;

    @Column(nullable = false)
    @NotNull
    private Boolean active;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private Location departure;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private Location arrival;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private RouteType routeType;

    @OneToMany(mappedBy = "destination")
    private List<TripSegment> tripSegments;


}
