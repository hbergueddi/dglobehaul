package com.geniescale.dglobehaul.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Driver extends AuditableEntity {



    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(length = 15,nullable = false)
    @Size(min = 6, max = 15)
    @NotNull
    private String nationalIdNumber;

    @Column(length = 25,nullable = false)
    @Size(min = 2, max = 25)
    @NotNull
    private String lastName;

    @Column(length = 25,nullable = false)
    @Size(min = 2, max = 25)
    @NotNull
    private String firstName;

    @Column(length = 20,nullable = false)
    @Size(min = 7, max = 20)
    @NotNull
    private String phone;

    @Column(length = 50)
    @Size(max = 50)
    @Email
    private String email;

    @Column(length = 200)
    @Size(max = 200)
    private String address;

    @Column(nullable = false)
    @NotNull
    private Boolean active;

    @ManyToOne
    private DriverContractType driverContractType;

    @ManyToOne
    private Status status;

   // @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL, orphanRemoval = true)
   @OneToMany(mappedBy = "driver")
    private List<DriverDoc> driverDocs;

}
