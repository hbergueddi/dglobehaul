package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class ClientContract extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false,length = 25)
    @Size(min = 2, max = 25)
    @NotNull
    private String contractNumber;

    @Column(nullable = false)
    @NotNull
    private LocalDate startDate;

    @Column(nullable = false)
    @NotNull
    private LocalDate endDate;

    @Column(nullable = false)
    @NotNull
    private Double totalAmount;

    private Integer paymentTermDays;
    
    @Column(nullable = false)
    @NotNull
    private boolean active = true;

    @Column(length = 200)
    @Size(min = 2, max = 200)
    private String description;

    @Column(length = 200)
    @Size(min = 2, max = 200)
    private String url;

    @ManyToOne(optional = false)
    @JoinColumn( nullable = false)
    @NotNull
    private Client client;

    @ManyToOne(optional = false)
    @JoinColumn( nullable = false)
    @NotNull
    private PaymentMethod paymentMode;
}
