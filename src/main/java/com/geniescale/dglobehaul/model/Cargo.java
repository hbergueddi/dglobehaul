package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Cargo extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private int quantity;
    private double weight;

    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    @NotNull
    private Product product;

    @ManyToOne
    private TripSegment tripSegment;

    @ManyToOne
    private TripPlanning tripPlanning;


}
