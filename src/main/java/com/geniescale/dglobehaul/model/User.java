package com.geniescale.dglobehaul.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
@EntityListeners(AuditingEntityListener.class)
public class User extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 50,nullable = false,unique = true)
    @Size(min = 2, max = 50)
    @NotNull
    private String username;

    @Column(length = 50,nullable = false)
    @Size(min = 2, max = 50)
    @NotNull
    private String password;

    @Column(length = 100,nullable = false,unique = true)
    @Size(min = 2, max = 100)
    @NotNull
    private String email;

    @Column(length = 30,nullable = false)
    @Size(min = 2, max = 30)
    @NotNull
    private String lastName;

    @Column(length = 30,nullable = false)
    @Size(min = 2, max = 30)
    @NotNull
    private String firstName;


    @Column(nullable = false)
    @NotNull
    private boolean enabled = true;

    @Column(nullable = false)
    @NotNull
    private boolean accountNonExpired = true;

    @Column(nullable = false)
    @NotNull
    private boolean accountNonLocked = true;

    @Column(nullable = false)
    @NotNull
    private boolean credentialsNonExpired = true;

    @Column(nullable = false)
    @NotNull
    private Integer failedLoginAttempts = 0;

    private LocalDateTime lockTime;

    @ManyToOne
    @JoinColumn(nullable = false)
    @NotNull
    private Role role;




}
