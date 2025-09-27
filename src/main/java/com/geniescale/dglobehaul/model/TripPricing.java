package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class TripPricing extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Double unitPrice;

    @Column(nullable = false)
    @NotNull
    private Double additionalCharges;

    @Column(nullable = false)
    @NotNull
    private Integer discount;

    @Column(nullable = false)
    @NotNull
    private boolean active = true;

    @Column(nullable = false)
    @NotNull
    private LocalDate startDate;

    @Column(nullable = false)
    @NotNull
    private LocalDate endDate;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Client client;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Destination destination;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Currency currency;

}
