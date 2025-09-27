package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Location extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false,length = 30)
    @Size(min = 2, max = 30)
    @NotNull
    private String label;

    @Column(nullable = false,length = 30)
    @Size(min = 2, max = 30)
    @NotNull
    private String city;

    @Column(nullable = false,length = 30)
    @Size(min = 2, max = 30)
    @NotNull
    private String region;

    @Column(nullable = false,length = 30)
    @Size(min = 2, max = 30)
    @NotNull
    private String country;

    @Column(nullable = false,length = 200)
    @Size(min = 2, max = 200)
    @NotNull
    private String address;

    @Column(nullable = false)
    @DecimalMin(value = "-90.0", inclusive = true, message = "Latitude must be >= -90")
    @DecimalMax(value = "90.0", inclusive = true, message = "Latitude must be <= 90")
    private Double latitude;

    @Column(nullable = false)
    @DecimalMin(value = "-180.0", inclusive = true, message = "Longitude must be >= -180")
    @DecimalMax(value = "180.0", inclusive = true, message = "Longitude must be <= 180")
    private Double longitude;
}
