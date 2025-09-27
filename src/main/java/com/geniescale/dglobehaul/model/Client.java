package com.geniescale.dglobehaul.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Client extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    @NotBlank
    @Size(min=2,max = 100)
    private String name;

    @Column(unique = true, length = 20,nullable = false)
    @Size(min=5,max = 20)
    private String ice;

    private Double creditLimit;

    @Embedded
    private ContactPerson contactPerson;

    @Column(length = 100)
    @Email
    @Size(min=6,max = 100)
    private String email;

    @Column( length = 20)
    @Size(min=12,max = 20)
    @NotNull
    private String phone;

    @Column( length = 20)
    @Size(min=12,max = 20)
    private String fax;

    @Column(length = 255)
    @Size(min=10,max = 255)
    private String billingAddress;

    @Column(length = 255)
    @Size(min=10,max = 255)
    private String deliveryAddress;

    private Integer paymentDueDays;

    @ManyToOne
    private PaymentMethod paymentMethod;


}
