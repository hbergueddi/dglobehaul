package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class MaintenanceIntervention extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    @NotNull
    @PastOrPresent
    private LocalDate interventionDate;

    @Column(nullable = false,length = 200)
    @Size(min = 10, max = 200)
    @NotNull
    private String description;

    @Column(length = 50)
    @Size(min = 2, max = 50)
    private String technicianName;

    private Double cost;

    @Column(nullable = false)
    @NotNull
    private Integer mileageAtIntervention;

    @Column(columnDefinition = "TEXT")
    @NotNull
    private String notes;

    @ManyToOne
    private Status status;
    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private Vehicle vehicle;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private InterventionType interventionType;

    @ManyToOne
    private Breakdown breakdown;

}
