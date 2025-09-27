package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class FuelStation extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 20,nullable = false)
    @Size(min = 2, max = 20)
    @NotNull
    private String label;

    @Column(length = 15)
    @Size(min = 2, max = 15)
    private String contactName;

    @Column(length = 100)
    @Size(min =6 , max = 100)
    private String contactEmail;

    @Column(length = 20,nullable = false)
    @Size(min = 12, max = 20)
    @NotNull
    private String contactPhone;

    @Column(length = 100,nullable = false)
    @Size(min = 6 , max = 100)
    @NotNull
    private String address;

}
